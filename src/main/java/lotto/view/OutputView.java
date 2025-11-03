package lotto.view;

import lotto.dto.LottosResponse;
import lotto.dto.WinningResults;
import lotto.model.Rank;

public class OutputView {

    public static final String ISSUED_TICKETS_COUNT_MESSAGE = System.lineSeparator() + "%d개를 구매했습니다." + System.lineSeparator();
    public static final String WINNING_STATISTICS_MESSAGE = System.lineSeparator() + "당첨 통계" + System.lineSeparator() + "---";
    public static final String RANK_COUNT_MESSAGE = " - %d개" + System.lineSeparator();
    public static final String TOTAL_RATE_OF_RETURN_MESSAGE = "총 수익률은 %.1f%%입니다.";

    public static void printErrorMessage(final String message) {
        System.out.println(message);
    }

    public void printIssuedTickets(final LottosResponse lottosResponse) {
        System.out.printf(ISSUED_TICKETS_COUNT_MESSAGE, lottosResponse.getTicketCount());
        lottosResponse.tickets().forEach(System.out::println);
    }

    public void printStatistics(final WinningResults results, final double rateOfReturn) {
        System.out.println(WINNING_STATISTICS_MESSAGE);
        printRankResult(results);
        printRateOfReturn(rateOfReturn);
    }

    private void printRankResult(final WinningResults results) {
        Rank[] ranks = {Rank.FIFTH, Rank.FOURTH, Rank.THIRD, Rank.SECOND, Rank.FIRST};
        for (Rank value : ranks) {
            System.out.print(value);
            System.out.printf(RANK_COUNT_MESSAGE, results.getNumberOfMatched(value));
        }
    }

    private void printRateOfReturn(final double rateOfReturn) {
        System.out.printf(TOTAL_RATE_OF_RETURN_MESSAGE, rateOfReturn);
    }
}
