package lotto.view;

import lotto.Lotto;
import lotto.constant.Message;
import lotto.domain.LottoStatistics;
import lotto.domain.LottoTickets;
import lotto.domain.Rank;

import java.util.Arrays;

public class OutputView {

    public void printPurchaseResult(LottoTickets tickets) {
        System.out.println();
        System.out.println(tickets.getSize() + Message.OUTPUT_PURCHASE_COUNT);
        for (Lotto lotto : tickets.getTickets()) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printStatistics(LottoStatistics statistics) {
        System.out.println();
        System.out.println(Message.OUTPUT_STATISTICS_HEADER);
        System.out.println(Message.OUTPUT_STATISTICS_DIVIDER);

        printRankStatistics(statistics);
        printProfitRate(statistics);
    }

    private void printRankStatistics(LottoStatistics statistics) {
        Arrays.stream(Rank.values())
                .filter(rank -> rank != Rank.NONE)
                .forEach(rank -> printRank(rank, statistics.getCountByRank(rank)));
    }

    private void printRank(Rank rank, long count) {
        String matchInfo = formatMatchInfo(rank);
        String prize = String.format("%,d원", rank.getPrize());
        System.out.println(matchInfo + " (" + prize + ") - " + count + "개");
    }

    private String formatMatchInfo(Rank rank) {
        if (rank == Rank.SECOND) {
            return rank.getMatchCount() + Message.OUTPUT_MATCH_COUNT + Message.OUTPUT_BONUS_MATCH;
        }
        return rank.getMatchCount() + Message.OUTPUT_MATCH_COUNT;
    }

    private void printProfitRate(LottoStatistics statistics) {
        double profitRate = statistics.calculateProfitRate();
        System.out.printf(Message.OUTPUT_PROFIT_RATE + "%n", profitRate);
    }

    public void printErrorMessage(String message) {
        System.out.println(message);
    }

    public void printInputPrompt(String message) {
        System.out.println(message);
    }
}
