package lotto.view;

import java.util.List;
import java.util.Map;

public class OutputView {

    private static final String PURCHASE_MESSAGE = "%d개를 구매했습니다.";
    private static final String STATISTICS_TITLE = "당첨 통계";
    private static final String STATISTICS_DIVIDER = "---";
    private static final String MATCH_RESULT_FORMAT = "%d개 일치 (%s원) - %d개";
    private static final String BONUS_MATCH_RESULT_FORMAT = "5개 일치, 보너스 볼 일치 (%s원) - %d개";
    private static final String PROFIT_MESSAGE = "총 수익률은 %.1f%%입니다.";

    private OutputView() {}

    // --- 구매 내역 출력 ---
    public static void printPurchasedLottos(List<List<Integer>> tickets) {
        System.out.println();
        System.out.printf(PURCHASE_MESSAGE, tickets.size());
        System.out.println();

        for (List<Integer> ticket : tickets) {
            System.out.println(ticket);
        }
    }

    // --- 당첨 통계 출력 ---
    public static void printStatisticsHeader() {
        System.out.println();
        System.out.println(STATISTICS_TITLE);
        System.out.println(STATISTICS_DIVIDER);
    }

    public static void printStatistics(Map<String, Integer> results) {
        for (Map.Entry<String, Integer> entry : results.entrySet()) {
            System.out.printf("%s - %d개%n", entry.getKey(), entry.getValue());
        }
    }

    // --- 수익률 출력 ---
    public static void printProfit(double profitRate) {
        System.out.printf(PROFIT_MESSAGE, profitRate);
        System.out.println();
    }

    // --- 에러 메시지 ---
    public static void printError(String message) {
        System.out.println(message);
    }
}
