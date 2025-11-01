package lotto.view;

import lotto.ConsoleMessage;

import static lotto.ConsoleMessage.*;
import static lotto.ConsoleMessage.PURCHASE_PRICE;

public class ConsoleOutput {


    public static void printPurchaseAmount() {
        System.out.println(PURCHASE_PRICE.getMessage());
    }

    public static void printPurchaseCount(int count) {
        System.out.println(count + PURCHASE_COUNT.getMessage());
    }

    public static void printLottoInputNumber() {
        System.out.println(LOTTO_INPUT.getMessage());
    }

    public static void printBonusNumber() {
        System.out.println(BONUS_INPUT.getMessage());
    }

    public static void printStatistics() {
        System.out.println(WINNING_STATISTICS.getMessage());
        System.out.println(LINE.getMessage());
    }

}
