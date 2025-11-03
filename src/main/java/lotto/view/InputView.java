package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    public static String inputPurchaseAmount() {
        System.out.println(IOMessage.INPUT_PURCHASE_AMOUNT.getMessage());
        return Console.readLine();
    }

    public static String inputWinningNumber() {
        System.out.println(IOMessage.INPUT_WINNING_NUMBER.getMessage());
        return Console.readLine();
    }

    public static String inputBonusNumber() {
        System.out.println(IOMessage.INPUT_BONUS_NUMBER.getMessage());
        return Console.readLine();
    }
}
