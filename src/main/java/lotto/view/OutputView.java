package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.Rank;

import java.util.List;
import java.util.Map;

public class OutputView {
    private static final String PURCHASE_COUNT_FORMAT = "%d개를 구매했습니다.";
    private static final String LOTTO_NUMBERS_FORMAT = "%s";
    private static final String WINNING_STATISTICS_HEADER = "\n당첨 통계\n---";
    private static final String RANK_STATISTICS_FORMAT = "%s - %d개";
    private static final String PROFIT_RATE_FORMAT = "총 수익률은 %.1f%%입니다.";

    public static void printPurchaseCount(int count) {
        System.out.println(String.format(PURCHASE_COUNT_FORMAT, count));
    }

    public static void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(String.format(LOTTO_NUMBERS_FORMAT, lotto.getNumbers()));
        }
        System.out.println();
    }

    public static void printWinningStatistics(Map<Rank, Integer> statistics) {
        System.out.println(WINNING_STATISTICS_HEADER);
        printRankStatistic(Rank.FIFTH, statistics.get(Rank.FIFTH));
        printRankStatistic(Rank.FOURTH, statistics.get(Rank.FOURTH));
        printRankStatistic(Rank.THIRD, statistics.get(Rank.THIRD));
        printRankStatistic(Rank.SECOND, statistics.get(Rank.SECOND));
        printRankStatistic(Rank.FIRST, statistics.get(Rank.FIRST));
    }

    private static void printRankStatistic(Rank rank, int count) {
        String description = getRankDescription(rank);
        System.out.println(String.format(RANK_STATISTICS_FORMAT, description, count));
    }

    private static String getRankDescription(Rank rank) {
        if (rank == Rank.FIRST) {
            return "6개 일치 (2,000,000,000원)";
        }
        if (rank == Rank.SECOND) {
            return "5개 일치, 보너스 볼 일치 (30,000,000원)";
        }
        if (rank == Rank.THIRD) {
            return "5개 일치 (1,500,000원)";
        }
        if (rank == Rank.FOURTH) {
            return "4개 일치 (50,000원)";
        }
        return "3개 일치 (5,000원)";
    }

    public static void printProfitRate(double profitRate) {
        System.out.println(String.format(PROFIT_RATE_FORMAT, profitRate));
    }
}

