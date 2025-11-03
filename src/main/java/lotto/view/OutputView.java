package lotto.view;

import lotto.domain.Rank;
import java.util.List;
import java.util.Map;

public class OutputView {

    private static final String PURCHASE_MESSAGE = "%d개를 구매했습니다.%n";
    private static final String STATISTICS_TITLE = "당첨 통계";
    private static final String STATISTICS_DIVIDER = "---";
    private static final String MATCH_RESULT_FORMAT = "%s - %d개%n";
    private static final String PROFIT_MESSAGE = "총 수익률은 %.1f%%입니다.%n";
    private static final String ERROR_PREFIX = "[ERROR] ";

    private OutputView() {}

    // --- 구매 내역 출력 ---
    public static void printTicketCount(int count) {
        System.out.println();
        System.out.printf(PURCHASE_MESSAGE, count);
    }

    public static void printLottos(List<?> tickets) {
        for (Object ticket : tickets) {
            System.out.println(ticket);
        }
    }

    // --- 당첨 통계 출력 ---
    public static void printStatistics(Map<Rank, Integer> results) {
        System.out.println();
        System.out.println(STATISTICS_TITLE);
        System.out.println(STATISTICS_DIVIDER);

        for (Rank rank : Rank.values()) {
            if (rank == Rank.NONE) continue;
            System.out.printf(MATCH_RESULT_FORMAT, rank.toString(), results.getOrDefault(rank, 0));
        }
    }

    // --- 수익률 출력 ---
    public static void printProfit(double profitRate) {
        System.out.printf(PROFIT_MESSAGE, profitRate);
    }

    // --- 에러 메시지 ---
    public static void printError(String message) {
        System.out.println(ERROR_PREFIX + message);
    }
}
