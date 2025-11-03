package lotto.infrastructure;

import lotto.domain.Lotto;
import lotto.domain.Rank;

import java.util.List;
import java.util.Map;

public class ConsoleOutputView {
    private static final String PURCHASE_MESSAGE = "개를 구매했습니다.";
    private static final String STATISTICS_HEADER = "당첨 통계";
    private static final String STATISTICS_SEPARATOR = "---";
    private static final String PROFIT_RATE_MESSAGE = "총 수익률은 %.1f%%입니다.";

    public void printPurchasedLottos(List<Lotto> lottos) {
        System.out.println();
        System.out.println(lottos.size() + PURCHASE_MESSAGE);
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers().toString());
        }
        System.out.println();
    }

    public void printStatistics(Map<Rank, Integer> results) {
        System.out.println(STATISTICS_HEADER);
        System.out.println(STATISTICS_SEPARATOR);
        printRankResults(results);
    }

    private void printRankResults(Map<Rank, Integer> results) {
        printRankResult(Rank.FIFTH, results);
        printRankResult(Rank.FOURTH, results);
        printRankResult(Rank.THIRD, results);
        printRankResult(Rank.SECOND, results);
        printRankResult(Rank.FIRST, results);
    }

    private void printRankResult(Rank rank, Map<Rank, Integer> results) {
        if (rank.getDescription() != null) {
            int count = results.get(rank);
            System.out.println(rank.getDescription() + " - " + count + "개");
        }
    }

    public void printProfitRate(double profitRate) {
        System.out.println(String.format(PROFIT_RATE_MESSAGE, profitRate));
    }
}

