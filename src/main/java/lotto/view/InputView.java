package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    public String inputPurchaseAmount() {
        System.out.println("\n" + IOMessage.INPUT_PURCHASE_AMOUNT.getMessage());
        return Console.readLine();
    }

    public String inputWinningNumber() {
        System.out.println("\n" + IOMessage.INPUT_WINNING_NUMBER.getMessage());
        return Console.readLine();
    }

    public String inputBonusNumber() {
        System.out.println("\n" + IOMessage.INPUT_BONUS_NUMBER.getMessage());
        return Console.readLine();
    }
}
