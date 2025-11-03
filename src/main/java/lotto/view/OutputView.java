package lotto.view;

import lotto.model.Lotto;
import lotto.model.LottoRank;
import lotto.model.LottoResult;
import lotto.model.LottoTickets;
import lotto.util.LottoFormatter;

import java.util.List;

public class OutputView {
    private static final String PURCHASED_TICKETS_MESSAGE = "\n%d개를 구매했습니다.";
    private static final String WINNING_STATISTICS_TITLE = "\n당첨 통계";
    private static final String SEPARATOR_LINE = "---";

    public void printLottoTickets(LottoTickets lottoTickets) {
        System.out.printf(PURCHASED_TICKETS_MESSAGE + "%n", lottoTickets.size());
        List<Lotto> tickets = lottoTickets.asList();
        for (Lotto ticket : tickets) {
            System.out.println(ticket.getNumbers());
        }
    }

    public void printStatistics(LottoResult result, double profitRate) {
        System.out.println(WINNING_STATISTICS_TITLE);
        System.out.println(SEPARATOR_LINE);

        LottoRank[] order = {
                LottoRank.FIFTH,
                LottoRank.FOURTH,
                LottoRank.THIRD,
                LottoRank.SECOND,
                LottoRank.FIRST
        };
        for (LottoRank rank : order) {
            String rankResult = LottoFormatter.formatRankResult(rank, result.countOf(rank));
            System.out.println(rankResult);
        }

        String formattedProfitRate = LottoFormatter.formatProfitRate(profitRate);
        System.out.println(formattedProfitRate);
    }

    public void printError(String message) {
        System.out.println(message);
    }
}
