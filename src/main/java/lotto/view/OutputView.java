package lotto.view;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.Rank;

public final class OutputView {

    private static final String ERROR_PREFIX = "[ERROR]";
    private static final String SEPARATOR = "---";
    private static final String MESSAGE_PURCHASE_COUNT = "%d개를 구매했습니다.";
    private static final String MESSAGE_YIELD = "총 수익률은 %s%%입니다.";
    private static final String MESSAGE_HEADER = "당첨 통계";

    private OutputView() {}

    public static void askCharge() {
        System.out.println("구입금액을 입력해 주세요.");
    }

    public static void askWinningNumbers() {
        System.out.println();
        System.out.println("당첨 번호를 입력해 주세요.");
    }

    public static void askBonusNumber() {
        System.out.println();
        System.out.println("보너스 번호를 입력해 주세요.");
    }

    public static void printPurchaseCount(int count) {
        System.out.println();
        System.out.printf((MESSAGE_PURCHASE_COUNT) + "%n", count);
    }

    public static void printTickets(List<Lotto> tickets) {
        tickets.forEach(ticket -> System.out.println(ticket.numbers()));
    }

    public static void printStatisticsHeader() {
        System.out.println();
        System.out.println(MESSAGE_HEADER);
        System.out.println(SEPARATOR);
    }

    public static void printWinningStatistics(int[] rankCount) {
        printLine(Rank.FIFTH, rankCount[Rank.FIFTH.ordinal()]);
        printLine(Rank.FOURTH, rankCount[Rank.FOURTH.ordinal()]);
        printLine(Rank.THIRD, rankCount[Rank.THIRD.ordinal()]);
        printLine(Rank.SECOND, rankCount[Rank.SECOND.ordinal()]);
        printLine(Rank.FIRST, rankCount[Rank.FIRST.ordinal()]);
    }

    public static void printEarningsRate(int totalPrize, int purchaseAmount) {
        if (purchaseAmount == 0) {
            System.out.printf((MESSAGE_YIELD) + "%n", "0.0");
            return;
        }

        double rate = ((double) totalPrize / purchaseAmount) * 100.0;
        double rounded = Math.round(rate * 10.0) / 10.0;
        System.out.printf((MESSAGE_YIELD) + "%n", formatOneDecimal(rounded));
    }

    public static void printError(String message) {
        String output = (message == null || message.isBlank())
                ? ERROR_PREFIX
                : message.startsWith(ERROR_PREFIX)
                        ? message
                        : ERROR_PREFIX + " " + message;
        System.out.println(output);
    }

    private static void printLine(Rank rank, int count) {
        System.out.println(rank.label() + count + "개");
    }

    private static String formatOneDecimal(double value) {
        return String.format("%.1f", value);
    }
}
