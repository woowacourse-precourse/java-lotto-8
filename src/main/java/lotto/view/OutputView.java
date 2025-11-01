package lotto.view;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import lotto.domain.Rank;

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

    public void printResult(Map<Rank, Integer> result) {
        System.out.println();
        System.out.println("당첨 통계\n" + "---");
        System.out.printf("3개 일치 (5,000원) - %d개\n"
                        + "4개 일치 (50,000원) - %d개\n"
                        + "5개 일치 (1,500,000원) - %d개\n"
                        + "5개 일치, 보너스 볼 일치 (30,000,000원) - %d개\n"
                        + "6개 일치 (2,000,000,000원) - %d개\n", result.getOrDefault(Rank.FIFTH, 0),
                result.getOrDefault(Rank.FOURTH, 0), result.getOrDefault(Rank.THIRD, 0),
                result.getOrDefault(Rank.SECOND, 0), result.getOrDefault(Rank.FIRST, 0));
    }

    public void printProfitRate(long prize, long purchaseAmount) {
        double rate = Math.round((double) (prize * 1000) / purchaseAmount) / 10.0;
        System.out.println("총 수익률은 " + rate + "%입니다.");
    }

    public void printExceptionMessage(IllegalArgumentException e) {
        System.out.println("[ERROR] " + e.getMessage());
    }
}
