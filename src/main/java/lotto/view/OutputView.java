package lotto.view;

import lotto.domain.model.Lotto;
import lotto.domain.model.Rank;

import java.util.List;
import java.util.Map;

public class OutputView {

    private static final String PURCHASE_MESSAGE = "%d개를 구매했습니다.%n";
    private static final String STATISTICS_TITLE = "당첨 통계";
    private static final String STATISTICS_DIVIDER = "---";
    private static final String MATCH_RESULT_FORMAT = "%s - %d개%n";
    private static final String PROFIT_MESSAGE = "총 수익률은 %.1f%%입니다.%n";

    private OutputView() {}

    public static void printTicketCount(int count) {
        System.out.println();
        System.out.printf(PURCHASE_MESSAGE, count);
    }

    public static void printLottos(List<Lotto> tickets) {
        tickets.forEach(System.out::println);
    }

    public static void printStatistics(Map<Rank, Integer> results) {
        System.out.println();
        System.out.println(STATISTICS_TITLE);
        System.out.println(STATISTICS_DIVIDER);

        List<Rank> ranks = List.of(Rank.FIFTH, Rank.FOURTH, Rank.THIRD, Rank.SECOND, Rank.FIRST);
        for (Rank rank : ranks) {
            System.out.printf(MATCH_RESULT_FORMAT, rank.toString(), results.getOrDefault(rank, 0));
        }
    }

    public static void printProfit(double profitRate) {
        System.out.printf(PROFIT_MESSAGE, profitRate);
    }

    public static void printError(String message) {
        System.out.println("[ERROR] " + message);
    }
}
