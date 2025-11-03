package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.Rank;

import java.util.List;

public class OutputView {

    private static final String PURCHASE_MESSAGE = "%d개를 구매했습니다.";
    private static final String STATISTICS_HEADER = "당첨 통계";
    private static final String STATISTICS_DIVIDER = "---";
    private static final String RANK_STATISTIC_FORMAT = "%s - %d개";
    private static final String PROFIT_RATE_MESSAGE = "총 수익률은 %.1f%%입니다.";
    private static final String ERROR_PREFIX = "[ERROR] ";

    public static void printPurchaseCount(int count) {
        System.out.println();
        System.out.printf((PURCHASE_MESSAGE) + "%n", count);
    }

    public static void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public static void printStatistics(int fifth, int fourth, int third, int second, int first) {
        System.out.println();
        System.out.println(STATISTICS_HEADER);
        System.out.println(STATISTICS_DIVIDER);
        System.out.printf((RANK_STATISTIC_FORMAT) + "%n", Rank.FIFTH.getDescription(), fifth);
        System.out.printf((RANK_STATISTIC_FORMAT) + "%n", Rank.FOURTH.getDescription(), fourth);
        System.out.printf((RANK_STATISTIC_FORMAT) + "%n", Rank.THIRD.getDescription(), third);
        System.out.printf((RANK_STATISTIC_FORMAT) + "%n", Rank.SECOND.getDescription(), second);
        System.out.printf((RANK_STATISTIC_FORMAT) + "%n", Rank.FIRST.getDescription(), first);
    }

    public static void printProfitRate(double profitRate) {
        System.out.printf((PROFIT_RATE_MESSAGE) + "%n", profitRate);
    }

    public static void printError(String message) {
        System.out.println(ERROR_PREFIX + message);
    }
}