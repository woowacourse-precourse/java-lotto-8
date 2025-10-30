package lotto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import lotto.common.snapshot.Statistics;
import lotto.model.Lotto;
import lotto.model.Money;
import lotto.model.PurchasedLottos;
import lotto.model.Rank;
import lotto.model.WinLotto;
import lotto.service.LottoService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoServiceTest {
    private final LottoService service = new LottoService();

    private static Lotto L(Integer... ns) {
        return new Lotto(List.of(ns));
    }

    @DisplayName("구입 금액만큼 로또 장수를 생성한다 (1000원=1장)")
    @Test
    void 구입_금액만큼_로또_장수를_생성한다() {
        Money money = new Money(5_000);
        PurchasedLottos purchased = service.createLottos(money);
        assertThat(purchased.size()).isEqualTo(5);
    }

    @DisplayName("matchCount는 교집합 개수를 반환한다")
    @Test
    void matchCount는_교집합_개수를_반환한다() {
        WinLotto win = new WinLotto(L(1, 2, 3, 4, 5, 6), 7);
        int count = service.matchCount(L(1, 2, 9, 10, 11, 12), win);
        assertThat(count).isEqualTo(2);
    }

    @DisplayName("evaluateRank는 보너스 여부 포함해 Rank를 판정한다")
    @Test
    void evaluateRank는_보너스_여부를_포함해_Rank를_판정한다() {
        WinLotto win = new WinLotto(L(1, 2, 3, 4, 5, 6), 7);

        assertThat(service.evaluateRank(L(1, 2, 3, 4, 5, 6), win)).isEqualTo(Rank.FIRST);
        assertThat(service.evaluateRank(L(1, 2, 3, 4, 5, 7), win)).isEqualTo(Rank.SECOND);
        assertThat(service.evaluateRank(L(1, 2, 3, 4, 5, 8), win)).isEqualTo(Rank.THIRD);
        assertThat(service.evaluateRank(L(1, 2, 3, 4, 9, 10), win)).isEqualTo(Rank.FOURTH);
        assertThat(service.evaluateRank(L(1, 2, 3, 11, 12, 13), win)).isEqualTo(Rank.FIFTH);
        assertThat(service.evaluateRank(L(40, 41, 42, 43, 44, 45), win)).isEqualTo(Rank.MISS);
    }

    @DisplayName("aggregateRanks는 등수별 개수를 집계한다")
    @Test
    void aggregateRanks는_등수별_개수를_집계한다() {
        WinLotto win = new WinLotto(L(1, 2, 3, 4, 5, 6), 7);
        PurchasedLottos purchased = new PurchasedLottos(List.of(
                L(1, 2, 3, 4, 5, 6),   // 1등
                L(1, 2, 3, 4, 5, 7),   // 2등
                L(1, 2, 3, 4, 5, 8),   // 3등
                L(1, 2, 3, 4, 9, 10),  // 4등
                L(1, 2, 3, 11, 12, 13),// 5등
                L(40, 41, 42, 43, 44, 45) // MISS
        ));

        Map<Rank, Long> counts = service.aggregateRanks(purchased, win);

        assertThat(counts.get(Rank.FIRST)).isEqualTo(1);
        assertThat(counts.get(Rank.SECOND)).isEqualTo(1);
        assertThat(counts.get(Rank.THIRD)).isEqualTo(1);
        assertThat(counts.get(Rank.FOURTH)).isEqualTo(1);
        assertThat(counts.get(Rank.FIFTH)).isEqualTo(1);
        assertThat(counts.get(Rank.MISS)).isEqualTo(1);
    }

    @DisplayName("calculateYield는 총 당첨금/구입금액*100(소수점1)로 계산한다")
    @Test
    void calculateYield는_총_소수점_1자리까지_계산한다() {
        WinLotto win = new WinLotto(L(1, 2, 3, 4, 5, 6), 7);
        PurchasedLottos purchased = new PurchasedLottos(List.of(
                L(1, 2, 3, 4, 5, 6),   // 1등: 2,000,000,000
                L(1, 2, 3, 4, 5, 8)    // 3등: 1,500,000
        ));
        Map<Rank, Long> counts = service.aggregateRanks(purchased, win);
        Money money = new Money(2_000); // 2장
        BigDecimal yield = service.calculateYield(counts, money);

        // (2,000,000,000 + 1,500,000) / 2,000 * 100 = 100,075,000.0 %
        assertThat(yield).isEqualTo(new BigDecimal("100075000.0"));
    }

    @DisplayName("summarize는 통계 맵과 수익률을 담은 Statistics를 반환한다")
    @Test
    void summarize는_통계_맵과_수익률을_담은_Statistics를_반환한다() {
        WinLotto win = new WinLotto(L(1, 2, 3, 4, 5, 6), 7);
        PurchasedLottos purchased = new PurchasedLottos(List.of(
                L(1, 2, 3, 4, 5, 6),
                L(1, 2, 3, 4, 5, 8)
        ));
        Money money = new Money(2_000);

        Statistics stats = service.summarize(purchased, win, money);

        assertThat(stats.lottoSnapshot().get(Rank.FIRST)).isEqualTo(1L);
        assertThat(stats.lottoSnapshot().get(Rank.THIRD)).isEqualTo(1L);
        assertThat(stats.yield()).isEqualTo(new BigDecimal("100075000.0"));
    }
}
