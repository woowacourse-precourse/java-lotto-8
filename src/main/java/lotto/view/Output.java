package lotto.view;

import java.util.List;
import java.util.Map;
import lotto.domain.LottoRank;

public class Output {
    private static final String CONFIRM_PURCHASE_MESSAGE = "\n%d개를 구매했습니다.";
    private static final String RESULTS_HEADER = "\n당첨 통계";
    private static final String SEPARATOR = "---";
    private static final String RESULT_FORMAT = "%d개 일치 (%,d원) - %d개";
    private static final String RESULT_BONUS_FORMAT = "%d개 일치, 보너스 볼 일치 (%,d원) - %d개";
    private static final String TOTAL_RETURN_RATE_MESSAGE = "총 수익률은 %.1f%%입니다.";
    private static final String ERROR_PREFIX = "[ERROR] ";

    private Output() { }

    public void printPurchaseConfirmation(int count) {
        System.out.println(String.format(CONFIRM_PURCHASE_MESSAGE, count));
    }

    public void printLottoTickets(List<List<Integer>> tickets) {
        for (List<Integer> ticket : tickets) {
            System.out.println(ticket);
        }
    }

    public void printResultsHeader() {
        System.out.println(RESULTS_HEADER);
        System.out.println(SEPARATOR);
    }

    public void printWinningStatistics(int match, int prize, int matchedCount) {
        System.out.println(String.format(RESULT_FORMAT, match, prize, matchedCount));
    }

    public void printTotalReturnRate(double rate) {
        System.out.println(String.format(TOTAL_RETURN_RATE_MESSAGE, rate));
    }

    public void printErrorMessage(String message) {
        System.out.println(ERROR_PREFIX + message);
    }
}