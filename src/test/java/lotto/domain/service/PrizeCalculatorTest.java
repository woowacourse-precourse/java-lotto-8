package lotto.domain.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import lotto.domain.model.LottoPurchaseAmount;
import lotto.domain.model.Rank;
import lotto.util.LottoConstants;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PrizeCalculatorTest {

    private final PrizeCalculator prizeCalculator = new PrizeCalculator();

    @DisplayName("총 상금이 0원일 경우 수익률은 0%이어야 한다")
    @Test
    void calculateProfitRate_zeroProfit() {
        LottoPurchaseAmount purchaseAmount = new LottoPurchaseAmount(5000);
        Map<Rank, Integer> rankCounts = Map.of();

        double rate = prizeCalculator.calculateProfitRate(rankCounts, purchaseAmount);

        assertThat(rate).isEqualTo(0.0);
    }

    @DisplayName("수익률은 소수점 둘째 자리까지 반올림되어 반환되어야 한다")
    @Test
    void calculateProfitRate_rounding() {
        LottoPurchaseAmount purchaseAmount = new LottoPurchaseAmount(10000);
        Map<Rank, Integer> rankCounts = Map.of(
                Rank.FIFTH, 1
        );

        double rate = prizeCalculator.calculateProfitRate(rankCounts, purchaseAmount);

        double expected = Math.round((5000.0 / 10000 * 100) * LottoConstants.PROFIT_SCALE)
                / (double) LottoConstants.PROFIT_SCALE;

        assertThat(rate).isEqualTo(expected);
        assertThat(rate).isEqualTo(50.00); // 50.00%
    }

    @DisplayName("당첨 결과 여러 건에 대한 수익률 계산")
    @Test
    void calculateProfitRate_multipleRanks() {
        LottoPurchaseAmount purchaseAmount = new LottoPurchaseAmount(14000);
        Map<Rank, Integer> rankCounts = Map.of(
                Rank.SECOND, 1,
                Rank.FOURTH, 2
        );

        long totalPrize = (Rank.SECOND.getPrize() * 1L) + (Rank.FOURTH.getPrize() * 2L);

        double expected = Math.round((totalPrize / (double) 14000 * 100) * LottoConstants.PROFIT_SCALE)
                / (double) LottoConstants.PROFIT_SCALE;

        double rate = prizeCalculator.calculateProfitRate(rankCounts, purchaseAmount);

        assertThat(rate).isEqualTo(expected);
    }
}
