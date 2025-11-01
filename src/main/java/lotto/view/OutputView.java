package lotto.view;

import java.util.List;

public class OutputView {
    private static final String PRINT_PURCHASE_COUNT = "\n%d개를 구매했습니다.\n";

    public static void printPurchaseCount(int purchaseCount) {
        System.out.printf(PRINT_PURCHASE_COUNT, purchaseCount);
    }

    public static void printLottoNumbers(List<Integer> lottoNumbers) {
        List<Integer> sortedNumbers = lottoNumbers.stream()
                .sorted()
                .toList();
        System.out.println(sortedNumbers);
    }
}
