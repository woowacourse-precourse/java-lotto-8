package lotto.view;

import java.util.Comparator;
import java.util.List;

public class OutputView {

    public void printPurchaseAmountRequest() {
        System.out.println("구입금액을 입력해 주세요.");
    }

    public void printPurchasedLottos(List<List<Integer>> lottos) {
        System.out.println();
        System.out.printf("%d개를 구매했습니다.%n", lottos.size());
        for (List<Integer> lotto : lottos) {
            System.out.print("[");
            lotto.sort(Comparator.naturalOrder());
            System.out.print(String.join(", ", lotto.stream().map(String::valueOf).toArray(String[]::new)));
            System.out.println("]");
        }
    }

    public void printWinningNumbersRequest() {
        System.out.println();
        System.out.println("당첨 번호를 입력해 주세요.");
    }

    public void printBonusNumberRequest() {
        System.out.println();
        System.out.println("보너스 번호를 입력해 주세요.");
    }
}
