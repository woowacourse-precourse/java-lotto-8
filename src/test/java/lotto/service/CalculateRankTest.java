package lotto.service;

import lotto.model.Lotto;
import lotto.model.LottoRank;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class CalculateRankTest {

    private CalculateRank calculateRank;
    private Lotto winningLotto; // 당첨 번호
    private int bonusNumber;    // 보너스 번호

    @BeforeEach
    void setUp() {
        calculateRank = new CalculateRank();
        winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        bonusNumber = 7;
    }

    @Test
    @DisplayName("구매한 로또들의 등수를 정확히 계산한다")
    void matchLottoTest() {
        ArrayList<Lotto> purchasedLottos = new ArrayList<>();
        purchasedLottos.add(new Lotto(List.of(1, 2, 3, 4, 5, 6)));
        purchasedLottos.add(new Lotto(List.of(1, 2, 3, 4, 5, 7)));
        purchasedLottos.add(new Lotto(List.of(1, 2, 3, 4, 5, 8)));
        purchasedLottos.add(new Lotto(List.of(1, 2, 3, 4, 8, 9)));
        purchasedLottos.add(new Lotto(List.of(1, 2, 3, 8, 9, 10)));
        purchasedLottos.add(new Lotto(List.of(10, 11, 12, 13, 14, 15)));
        purchasedLottos.add(new Lotto(List.of(1, 2, 8, 9, 10, 11)));

        List<LottoRank> ranks = calculateRank.matchLotto(purchasedLottos, winningLotto, bonusNumber);

        assertThat(ranks).containsExactlyInAnyOrder(
                LottoRank.FIRST,
                LottoRank.SECOND,
                LottoRank.THIRD,
                LottoRank.FOURTH,
                LottoRank.FIFTH,
                LottoRank.MISS,
                LottoRank.MISS
        );
    }

    @Test
    @DisplayName("등수 목록으로 총상금을 정확히 계산한다")
    void calculateLottoReturnTest() {
        List<LottoRank> ranks = List.of(LottoRank.FIRST, LottoRank.FIFTH, LottoRank.MISS);
        long expectedPrize = LottoRank.FIRST.getPrize() + LottoRank.FIFTH.getPrize() + LottoRank.MISS.getPrize();

        long totalPrize = calculateRank.calculateLottoReturn(ranks);

        assertThat(totalPrize).isEqualTo(expectedPrize);
        assertThat(totalPrize).isEqualTo(2_000_005_000L);
    }

    @Test
    @DisplayName("총상금과 구매금액으로 수익률을 정확히 계산한다")
    void calculateReturnRateTest() {
        long totalPrize = 5_000L;
        int money = 8_000;
        double expectedRate = 62.5;

        double profitRate = calculateRank.calculateReturnRate(totalPrize, money);

        assertThat(profitRate).isEqualTo(expectedRate);
    }

    @Test
    @DisplayName("구매금액이 0일 때 0.0을 반환한다")
    void calculateReturnRateZeroMoneyTest() {
        long totalPrize = 5_000L;
        int money = 0;

        double profitRate = calculateRank.calculateReturnRate(totalPrize, money);

        assertThat(profitRate).isEqualTo(0.0);
    }

    @Test
    @DisplayName("등수 목록으로 통계 Map을 정확히 생성한다")
    void calculateStatsTest() {
        List<LottoRank> ranks = List.of(
                LottoRank.FIFTH, LottoRank.FOURTH, LottoRank.MISS,
                LottoRank.MISS, LottoRank.FIFTH, LottoRank.MISS
        );

        Map<LottoRank, Long> stats = calculateRank.calculateStats(ranks);

        assertThat(stats.getOrDefault(LottoRank.FIFTH, 0L)).isEqualTo(2);
        assertThat(stats.getOrDefault(LottoRank.FOURTH, 0L)).isEqualTo(1);
        assertThat(stats.getOrDefault(LottoRank.MISS, 0L)).isEqualTo(3);

        assertThat(stats.getOrDefault(LottoRank.FIRST, 0L)).isEqualTo(0);
    }
}
