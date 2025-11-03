package lotto.view;

import lotto.domain.LottoStatistics;
import lotto.domain.LottoTickets;
import lotto.domain.Rank;

import java.text.DecimalFormat;
import java.util.List;
import java.util.Map;

public class OutputView {
    private static final String LOTTO_COUNT_MESSAGE = "%d개를 구매했습니다.";
    private static final String STATISTICS_HEADER = "당첨 통계";
    private static final String STATISTICS_SEPARATOR = "---";
    private static final String STATISTICS_LINE_FORMAT = "%d개 일치 (%s원) - %d개";
    private static final String STATISTICS_LINE_WITH_BONUS_FORMAT = "%d개 일치, 보너스 볼 일치 (%s원) - %d개";
    private static final String PROFIT_RATE_MESSAGE = "총 수익률은 %.1f%%입니다.";

    private OutputView() {
    }

    public static void printLottoTickets(LottoTickets tickets) {
        System.out.println(String.format(LOTTO_COUNT_MESSAGE, tickets.getCount()));
        for (lotto.Lotto lotto : tickets.getLottos()) {
            printLottoNumbers(lotto);
        }
        System.out.println();
    }

    private static void printLottoNumbers(lotto.Lotto lotto) {
        List<Integer> numbers = lotto.getNumbers();
        String numbersString = formatNumbers(numbers);
        System.out.println(numbersString);
    }

    private static String formatNumbers(List<Integer> numbers) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < numbers.size(); i++) {
            sb.append(numbers.get(i));
            if (i < numbers.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static void printStatistics(LottoStatistics statistics, int purchaseAmount) {
        System.out.println(STATISTICS_HEADER);
        System.out.println(STATISTICS_SEPARATOR);
        Map<Rank, Integer> rankCounts = statistics.getRankCounts();
        printRankStatistics(rankCounts);
        printProfitRate(statistics, purchaseAmount);
    }

    private static void printRankStatistics(Map<Rank, Integer> rankCounts) {
        printRankStatistics(rankCounts, Rank.FIFTH);
        printRankStatistics(rankCounts, Rank.FOURTH);
        printRankStatistics(rankCounts, Rank.THIRD);
        printRankStatistics(rankCounts, Rank.SECOND);
        printRankStatistics(rankCounts, Rank.FIRST);
    }

    private static void printRankStatistics(Map<Rank, Integer> rankCounts, Rank rank) {
        if (rank == Rank.NONE) {
            return;
        }
        int count = rankCounts.get(rank);
        String prizeFormatted = formatPrize(rank.getPrize());
        if (rank.hasBonus()) {
            System.out.println(String.format(STATISTICS_LINE_WITH_BONUS_FORMAT,
                    rank.getMatchCount(), prizeFormatted, count));
            return;
        }
        System.out.println(String.format(STATISTICS_LINE_FORMAT,
                rank.getMatchCount(), prizeFormatted, count));
    }

    private static String formatPrize(long prize) {
        DecimalFormat formatter = new DecimalFormat("#,###");
        return formatter.format(prize);
    }

    private static void printProfitRate(LottoStatistics statistics, int purchaseAmount) {
        double profitRate = statistics.calculateProfitRate(purchaseAmount);
        System.out.println(String.format(PROFIT_RATE_MESSAGE, profitRate));
    }
}

