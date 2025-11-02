package lotto.service;

import lotto.domain.value.Money;

public class ProfitCalculator {
    private static final int PERCENTAGE_MULTIPLIER = 100;
    private static final double ROUNDING_SCALE = 10.0;

    public double calculate(Money investment, int totalPrize) {
        if (investment.getAmount() == 0) {
            return 0.0;
        }
        double profitRate = calculateProfitRate(investment, totalPrize);
        return roundToFirstDecimal(profitRate);
    }

    private double calculateProfitRate(Money investment, int totalPrize) {
        return (double) totalPrize / investment.getAmount() * PERCENTAGE_MULTIPLIER;
    }

    private double roundToFirstDecimal(double value) {
        return Math.round(value * ROUNDING_SCALE) / ROUNDING_SCALE;
    }
}
