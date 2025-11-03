package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.Rank;
import java.util.List;
import java.util.Map;

public class OutputHandler {
    private static final String PURCHASE_FORMAT = "%d개를 구매했습니다.";
    private static final String LOTTO_FORMAT = "%s";
    private static final String STATISTICS_TITLE = "당첨 통계";
    private static final String STATISTICS_SEPARATOR = "---";
    private static final String RATE_OF_RETURN_FORMAT = "총 수익률은 %.1f%%입니다.";
    private static final String RANK_MESSAGE_FORMAT = "%d개 일치 (%,d원) - %d개";
    private static final String SECOND_RANK_MESSAGE_FORMAT = "5개 일치, 보너스 볼 일치 (%,d원) - %d개";
    private static final int DEFAULT_COUNT = 0;

    public void printPurchaseMessage(int quantity) {
        System.out.println();
        System.out.printf(PURCHASE_FORMAT, quantity);
        System.out.println();
    }

    public void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(formatLotto(lotto));
        }
    }

    public void printStatistics(Map<Rank, Integer> rankCounts) {
        System.out.println();
        System.out.println(STATISTICS_TITLE);
        System.out.println(STATISTICS_SEPARATOR);
        printRankCounts(rankCounts);
    }

    private void printRankCounts(Map<Rank, Integer> rankCounts) {
        printRankCount(Rank.FIFTH, rankCounts);
        printRankCount(Rank.FOURTH, rankCounts);
        printRankCount(Rank.THIRD, rankCounts);
        printRankCount(Rank.SECOND, rankCounts);
        printRankCount(Rank.FIRST, rankCounts);
    }

    private void printRankCount(Rank rank, Map<Rank, Integer> rankCounts) {
        int count = rankCounts.getOrDefault(rank, DEFAULT_COUNT);
        String message = formatRankMessage(rank, count);
        System.out.println(message);
    }

    private String formatRankMessage(Rank rank, int count) {
        if (rank == Rank.SECOND) {
            return String.format(SECOND_RANK_MESSAGE_FORMAT, rank.prize(), count);
        }
        return String.format(RANK_MESSAGE_FORMAT, rank.matchCount(), rank.prize(), count);
    }

    public void printRateOfReturn(double rateOfReturn) {
        System.out.printf(RATE_OF_RETURN_FORMAT, rateOfReturn);
        System.out.println();
    }

    private String formatLotto(Lotto lotto) {
        return String.format(LOTTO_FORMAT, lotto.getNumbers().toString());
    }
}
