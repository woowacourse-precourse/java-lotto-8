package lotto.view;

public class OutputView {
    private static final String PRINT_PURCHASE_COUNT = "%d개를 구매했습니다.\n";

    public static void printPurchaseCount(int purchaseCount) {
        System.out.printf(PRINT_PURCHASE_COUNT, purchaseCount);
    }
}
