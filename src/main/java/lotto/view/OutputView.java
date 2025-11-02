package lotto.view;

import java.util.List;
import java.util.Map;

public class OutputView {

    public void printPurchaseCount(int count) {
        System.out.println(count + "개를 구매했습니다.");
    }

    public void printLottos(List<List<Integer>> lottos) {
        lottos.forEach(System.out::println);
    }

    public void printStatistics(Map<Integer, Integer> rankCount, double yield) {
        System.out.println("당첨 통계");
        System.out.println("---------");
        System.out.println("3개 일치 (5,000원) - " + rankCount.getOrDefault(5, 0) + "개");
        System.out.println("4개 일치 (50,000원) - " + rankCount.getOrDefault(4, 0) + "개");
        System.out.println("5개 일치 (1,500,000원) - " + rankCount.getOrDefault(3, 0) + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + rankCount.getOrDefault(2, 0) + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + rankCount.getOrDefault(1, 0) + "개");
        System.out.printf("총 수익률은 %.1f%%입니다.%n", yield);
    }


    public void printError(String message) {
        System.out.println(message);
    }
}
