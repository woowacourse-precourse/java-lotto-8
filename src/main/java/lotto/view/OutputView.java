package lotto.view;

import lotto.common.snapshot.LottoListSnapshot;
import lotto.common.snapshot.Statistics;

public class OutputView {
    private static final String NEW_LINE = "\n";
    private static final String TICKET_OUTPUT_MESSAGE = "개를 구매했습니다.";
    private static final String WIN_STATISTICS_INPUT_MESSAGE = "당첨 통계";
    private static final String DASH = "---";

    public final void printTicketOutput(long numberOfTicket) {
        System.out.println(NEW_LINE + numberOfTicket + TICKET_OUTPUT_MESSAGE);
    }

    public final void printWinLottoOutput(final Statistics statistics) {
        System.out.println(NEW_LINE + WIN_STATISTICS_INPUT_MESSAGE);
        System.out.println(DASH);
        System.out.println(statistics.formattedSummary());
    }

    public final void printPurchasedTicketList(LottoListSnapshot snapshot) {
        System.out.println(snapshot.formattedList());
    }
}
