package lotto.domain;

public class ProfitRate {
    private static final int PERCENTAGE_MULTIPLIER = 100;
    private static final int ROUNDING_SCALE = 10;

    private final double rate;

    private ProfitRate(double rate) {
        this.rate = rate;
    }

    public static ProfitRate from(PrizeMoney totalPrize, Money investmentAmount) {
        double calculatedRate = calculateRate(totalPrize, investmentAmount);
        return new ProfitRate(calculatedRate);
    }

    private static double calculateRate(PrizeMoney totalPrize, Money investmentAmount) {
        return (double) totalPrize.getAmountForCalculation()
                / investmentAmount.getAmountForCalculation()
                * PERCENTAGE_MULTIPLIER;
    }

    public String toFormattedString() {
        double rounded = Math.round(rate * ROUNDING_SCALE) / (double) ROUNDING_SCALE;
        return String.format("%,.1f", rounded);
    }
}