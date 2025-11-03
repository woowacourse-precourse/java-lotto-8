package lotto.view;

import java.util.List;

public class OutputView {
    private static final String PURCHASED_MESSAGE = "%d개를 구매했습니다.%n";

    // 구매한 로또 목록 출력
    public static void printLottos(List<List<Integer>> lottos) {
        System.out.printf(PURCHASED_MESSAGE, lottos.size());
        for (List<Integer> lotto : lottos) {
            System.out.println(lotto);
        }
    }

    // 당첨 통계 헤더
    public static void printStatisticsHeader() {
        System.out.println("\n당첨 통계");
        System.out.println("---");
    }

    // 등수별 통계 결과 출력
    public static void printResult(String result) {
        System.out.println(result);
    }

    // 총 수익률 출력
    public static void printProfitRate(double rate) {
        System.out.printf("총 수익률은 %.1f%%입니다.%n", rate);
    }
}
