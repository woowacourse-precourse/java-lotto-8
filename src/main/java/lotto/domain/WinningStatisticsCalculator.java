package lotto.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;
import java.util.Map.Entry;

public class WinningStatisticsCalculator {

    private static final BigDecimal PERCENTAGE = new BigDecimal("100");
    private static final int PROFIT_RATE_SCALE = 1;

    public Statistics calculate(Lottos lottos, WinningLotto winningLotto, Wallet wallet) {
        Map<Rank, Integer> rankCounts = lottos.checkResults(winningLotto);
        Money initialInvestment = wallet.getInitialInvestment();

        BigDecimal totalPrize = calculateTotalPrize(rankCounts);
        BigDecimal profitRate = calculateProfitRate(totalPrize, initialInvestment);

        return new Statistics(rankCounts, profitRate);
    }

    private BigDecimal calculateTotalPrize(Map<Rank, Integer> rankCounts) {
        BigDecimal totalPrize = BigDecimal.ZERO;

        for (Entry<Rank, Integer> entry : rankCounts.entrySet()) {
            Rank rank = entry.getKey();
            Integer count = entry.getValue();

            BigDecimal calculatedPrize = rank.getPrize().multiply(BigDecimal.valueOf(count));

            totalPrize = totalPrize.add(calculatedPrize);
        }

        return totalPrize;
    }

    private BigDecimal calculateProfitRate(BigDecimal totalPrize, Money initialInvestment) {
        BigDecimal initialInvestmentAmount = initialInvestment.getAmount();

        BigDecimal profitRate = totalPrize.multiply(PERCENTAGE)
                .divide(initialInvestmentAmount, PROFIT_RATE_SCALE, RoundingMode.HALF_UP);

        return profitRate;
    }
}
