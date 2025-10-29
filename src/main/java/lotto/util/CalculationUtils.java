package lotto.util;

public class CalculationUtils {

    private CalculationUtils() {
    }

    public static int purchaseQuantityReturn(int purchaseAmount){
        return purchaseAmount / 1000;
    }

    public static double calculateProfitRate(int purchaseAmount, int winningAmount){
        return ((double) winningAmount / purchaseAmount) * 100;
    }
}
