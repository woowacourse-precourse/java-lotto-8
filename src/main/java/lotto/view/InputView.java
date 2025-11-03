package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Scanner;
import lotto.constants.Message;

public class InputView {

    public InputView() {
    }

    public String readPurchaseAmount() {
        System.out.println(Message.REQUEST_PURCHASE_AMOUNT.getMessage());
        return Console.readLine();
    }

    public String readWinningNumbers() {
        System.out.println(Message.REQUEST_WINNING_NUMBERS.getMessage());
        return Console.readLine();
    }

    public String readBonusNumber() {
        System.out.println(Message.REQUEST_BONUS_NUMBER.getMessage());
        return Console.readLine();
    }
}
