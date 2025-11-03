package lotto;

public class ResultPrinter {
    private static final String STATISTICS_HEADER = "당첨 통계";
    private static final String STATISTICS_SEPARATOR = "---";
    private static final String PROFIT_RATE_MESSAGE = "총 수익률은 %.1f%%입니다.";

    public void printStatistics(WinningResult result) {
        System.out.println(STATISTICS_HEADER);
        System.out.println(STATISTICS_SEPARATOR);
        printRankStatistics(result);
    }

    private void printRankStatistics(WinningResult result) {
        printRankStatistic(result, LottoRank.FIFTH);
        printRankStatistic(result, LottoRank.FOURTH);
        printRankStatistic(result, LottoRank.THIRD);
        printRankStatistic(result, LottoRank.SECOND);
        printRankStatistic(result, LottoRank.FIRST);
    }

    private void printRankStatistic(WinningResult result, LottoRank rank) {
        int count = result.getCount(rank);
        String description = rank.getDescription();
        if (!description.isEmpty()) {
            System.out.println(description + " - " + count + "개");
        }
    }

    public void printProfitRate(double profitRate) {
        System.out.printf(PROFIT_RATE_MESSAGE + "%n", profitRate);
    }
}
