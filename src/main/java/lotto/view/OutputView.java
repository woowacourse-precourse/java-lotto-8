package lotto.view;

import java.util.List;

public class OutputView {

    public static void printPurchasedLottos(List<List<Integer>> tickets) {
        System.out.println(tickets.size() + "개를 구매했습니다.");
        for (List<Integer> ticket : tickets) {
            System.out.println(ticket);
        }
    }

    public static void printStatistics() {
        System.out.println("\n당첨 통계");
        System.out.println("---");
    }
}