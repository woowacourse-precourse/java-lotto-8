package lotto;

public class ProfitCalculator {
    private static final int ROUND_TO_SECOND_DECIMAL = 2;

    public double calculateProfitRate(long totalPrize, int purchaseAmount) {
        if (purchaseAmount == 0) {
            return 0.0;
        }
        double profitRate = (double) totalPrize / purchaseAmount * 100;
        return roundToSecondDecimal(profitRate);
    }

    private double roundToSecondDecimal(double value) {
        double multiplier = Math.pow(10, ROUND_TO_SECOND_DECIMAL);
        return Math.round(value * multiplier) / multiplier;
    }
}
