package lotto;

import java.util.List;

public class OutputView {
    private static final String PURCHASE_MESSAGE_FORMAT = "%d개를 구매했습니다.";
    private static final String WINNING_STATISTICS_HEADER = "당첨 통계";
    private static final String SEPARATOR = "---";
    private static final String WINNING_COUNT_FORMAT = "%s - %d개";
    private static final String PROFIT_RATE_FORMAT = "총 수익률은 %.1f%%입니다.";

    public void printPurchaseCount(int count) {
        System.out.println();
        System.out.println(String.format(PURCHASE_MESSAGE_FORMAT, count));
    }

    public void printLottos(Lottos lottos) {
        for (Lotto lotto : lottos.getLottos()) {
            List<Integer> sortedNumbers = lotto.getNumbers().stream()
                    .sorted()
                    .toList();
            System.out.println(sortedNumbers);
        }
    }

    public void printWinningStatistics(WinningStatistics statistics) {
        System.out.println();
        System.out.println(WINNING_STATISTICS_HEADER);
        System.out.println(SEPARATOR);
        
        printRankStatistics(Rank.FIFTH, statistics);
        printRankStatistics(Rank.FOURTH, statistics);
        printRankStatistics(Rank.THIRD, statistics);
        printRankStatistics(Rank.SECOND, statistics);
        printRankStatistics(Rank.FIRST, statistics);
    }

    private void printRankStatistics(Rank rank, WinningStatistics statistics) {
        int count = statistics.countByRank(rank);
        System.out.println(String.format(WINNING_COUNT_FORMAT, rank.getDescription(), count));
    }

    public void printProfitRate(double profitRate) {
        System.out.println(String.format(PROFIT_RATE_FORMAT, profitRate));
    }
}

