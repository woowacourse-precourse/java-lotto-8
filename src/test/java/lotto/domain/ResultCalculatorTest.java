package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ResultCalculatorTest {
    private ResultCalculator resultCalculator;

    @BeforeEach
    void setUp() {
        resultCalculator = new ResultCalculator();
    }

    @DisplayName("로또 목록과 당첨 번호를 받아 각 등수별 당첨 통계를 정확히 계산한다.")
    @Test
    void 로또_목록과_당첨_번호를_받아_당첨_통계를_계산한다() {
        List<Lotto> purchasedLottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),    // 1등
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),    // 2등
                new Lotto(List.of(1, 2, 3, 4, 5, 8)),    // 3등
                new Lotto(List.of(1, 2, 3, 4, 8, 9)),    // 4등
                new Lotto(List.of(1, 2, 3, 8, 9, 10)),   // 5등
                new Lotto(List.of(11, 12, 13, 14, 15, 16)) // 꽝
        );
        WinningLotto winningLotto = new WinningLotto(new Lotto(List.of(1, 2, 3, 4, 5, 6)), 7);

        Map<LottoRank, Integer> statistics = resultCalculator.getStatistics(purchasedLottos, winningLotto);

        assertThat(statistics.get(LottoRank.FIRST)).isEqualTo(1);
        assertThat(statistics.get(LottoRank.SECOND)).isEqualTo(1);
        assertThat(statistics.get(LottoRank.THIRD)).isEqualTo(1);
        assertThat(statistics.get(LottoRank.FOURTH)).isEqualTo(1);
        assertThat(statistics.get(LottoRank.FIFTH)).isEqualTo(1);
        assertThat(statistics.get(LottoRank.NONE)).isEqualTo(1);
    }

    @DisplayName("당첨 통계와 구매 금액을 바탕으로 총 수익률을 정확히 계산한다.")
    @Test
    void 당첨_통계와_구매_금액을_바탕으로_수익률을_계산한다() {
        Map<LottoRank, Integer> statistics = new EnumMap<>(LottoRank.class);
        statistics.put(LottoRank.FIFTH, 1); // 5등 1개 당첨 (5,000원)
        int purchaseAmount = 8000;

        double profitRate = resultCalculator.getProfitRate(statistics, purchaseAmount);

        assertThat(profitRate).isEqualTo(62.5);
    }

    @DisplayName("구매 금액이 0일 경우 수익률은 0.0을 반환한다.")
    @Test
    void 구매_금액이_0일_경우_수익률은_0을_반환한다() {
        Map<LottoRank, Integer> statistics = new EnumMap<>(LottoRank.class);
        statistics.put(LottoRank.FIFTH, 1);
        int purchaseAmount = 0;

        double profitRate = resultCalculator.getProfitRate(statistics, purchaseAmount);

        assertThat(profitRate).isEqualTo(0.0);
    }
}
