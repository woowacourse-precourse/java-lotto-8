package lotto.service;

public final class YieldCalculator {
    private YieldCalculator() {
    }

    public static double yieldRate(final long totalPrize, final int amountSpent) {
        validateAmount(amountSpent);
        double rate = (double) totalPrize / amountSpent * 100;
        return Math.round(rate * 10) / 10.0;
    }

    private static void validateAmount(final int amountSpent) {
        if (amountSpent <= 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 0보다 커야 합니다.");
        }
    }
}
