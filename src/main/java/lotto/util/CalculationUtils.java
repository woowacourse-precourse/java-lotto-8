package lotto.util;

public class CalculationUtils {

    private CalculationUtils() {
    }

    public static int purchaseQuantityReturn(String purchaseAmount){
        int purchaseQuantity = Integer.parseInt(purchaseAmount);
        return purchaseQuantity / 1000;
    }

    public static double calculateProfitRate(int purchaseAmount, int winningAmount){
        return ((double) winningAmount / purchaseAmount) * 100;
    }
}
