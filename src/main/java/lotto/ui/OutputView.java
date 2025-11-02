package lotto.ui;

import java.util.List;

import lotto.util.OutputMessage;

public class OutputView {

    public static void printPurchasePrompt() {
        System.out.println(OutputMessage.PURCHASE_PROMPT);
    }

    public static void printWinningNumberPrompt() {
        System.out.println(OutputMessage.WINNING_NUMBER_PROMPT);
    }

    public static void printBonusNumberPrompt() {
        System.out.println(OutputMessage.BONUS_NUMBER_PROMPT);
    }

    public static void printPurchaseCount(int count) {
        System.out.printf((OutputMessage.PURCHASE_COUNT_FORMAT) + "%n", count);
    }

    public static void printTickets(List<List<Integer>> tickets) {
        for (List<Integer> numbers : tickets) {
            System.out.println(numbers);
        }
    }

    public static void printStatisticsHeader() {
        System.out.println(OutputMessage.STATISTICS_HEADER);
        System.out.println(OutputMessage.STATISTICS_DIVIDER);
    }

    public static void printProfit(double profitRate) {
        System.out.printf((OutputMessage.PROFIT_FORMAT) + "%n", profitRate);
    }

    public static void printRankResult(String rankMessage, int count) {
        System.out.printf((OutputMessage.RANK_RESULT_FORMAT) + "%n", rankMessage, count);
    }

    public static void printError(String message) {
        System.out.println(message);
    }
}
