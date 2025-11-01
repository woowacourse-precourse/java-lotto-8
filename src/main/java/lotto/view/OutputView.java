package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Rank;

import java.util.List;
import java.util.Map;

public class OutputView {

    private static final String RETURN_RATE_MESSAGE_FORMAT = "총 수익률은 %.1f%%입니다.\n";
    private static final String RANK_STATISTICS_MESSAGE_FORMAT = "%s (%,d원) - %d개\n";

    public void printMessage(String message) {
        System.out.println(message);
    }

    public void printError(String message) {
        System.out.println(message);
    }

    public void printPurchaseConfirmation(int quantity) {
        System.out.println("\n" + quantity + Message.PURCHASE_QUANTITY.getMessage());
    }

    public void printPurchasedLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printWinningStatisticsHeader() {
        System.out.println(Message.WINNING_STATISTICS.getMessage());
    }

    public void printWinningStatistics(LottoResult result) {
        Map<Rank, Integer> rankCounts = result.getStatistics();

        // NONE 등급을 제외하고 출력
        printRankStatistics(Rank.FIFTH, rankCounts);
        printRankStatistics(Rank.FOURTH, rankCounts);
        printRankStatistics(Rank.THIRD, rankCounts);
        printRankStatistics(Rank.SECOND, rankCounts);
        printRankStatistics(Rank.FIRST, rankCounts);
    }

    public void printReturnRate(double returnRate) {
        System.out.printf(RETURN_RATE_MESSAGE_FORMAT, returnRate);
    }

    private void printRankStatistics(final Rank rank, final Map<Rank, Integer> rankCounts) {
        System.out.printf(RANK_STATISTICS_MESSAGE_FORMAT,
                rank.getDescription(),
                rank.getPrizeMoney(),
                rankCounts.get(rank));
    }
}
