package lotto.view;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoNumber;

public class OutputView {
    private static final String PRINT_PURCHASE_COUNT = "\n%d개를 구매했습니다.\n";

    public static void printPurchaseCount(int purchaseCount) {
        System.out.printf(PRINT_PURCHASE_COUNT, purchaseCount);
    }

    public static void printLottoNumbers(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            printLottoNumber(lotto.getNumbers());
        }
        System.out.println();
    }

    private static void printLottoNumber(List<LottoNumber> lottoNumbers) {
        List<Integer> sortedNumbers = lottoNumbers.stream()
                .map(LottoNumber::getNumber)
                .sorted()
                .toList();
        System.out.println(sortedNumbers);
    }
}
