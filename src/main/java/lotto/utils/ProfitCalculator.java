package lotto.utils;

public class ProfitCalculator {
    private ProfitCalculator() {}

    public static double calculateYield(int totalPrize, int inputMoney) {
        double divide = ((double)totalPrize / inputMoney) * 100;
        return Math.round(divide * 10) / 10.0;
    }
}
