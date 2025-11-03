package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.util.Constants;

public class InputView {

    public String readPurchaseAmount() {
        System.out.println(Constants.INPUT_PURCHASE_AMOUNT);
        return Console.readLine();
    }

    public String readWinningNumbers() {
        System.out.println(Constants.INPUT_WINNING_NUMBERS);
        return Console.readLine();
    }

    public String readBonusNumber() {
        System.out.println(Constants.INPUT_BONUS_NUMBER);
        return Console.readLine();
    }

}
