package lotto;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    static String readPurchaseAmount() {
        System.out.println(OutputMessage.REQUEST_PURCHASE_AMOUNT.getMessage());
        return Console.readLine();
    }

    static String readWinningNumbers() {
        System.out.println(OutputMessage.REQUEST_WINNING_NUMBERS.getMessage());
        return Console.readLine();
    }

    static String readBonusNumber() {
        System.out.println(OutputMessage.REQUEST_BONUS_NUMBER.getMessage());
        return Console.readLine();
    }
}
