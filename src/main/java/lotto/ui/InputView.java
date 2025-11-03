package lotto.ui;

import camp.nextstep.edu.missionutils.Console;
import lotto.global.constant.message.LottoMessage;

public class InputView {

    public InputView() {
    }

    public String readPurchaseAmount() {
        System.out.println(LottoMessage.INPUT_MONEY_AMOUNT.getText());
        return Console.readLine();
    }

    public String readWinnerLotto() {
        System.out.println(LottoMessage.INPUT_WINNER_NUMBERS.getText());
        return Console.readLine();
    }

    public String readBonusNumber() {
        System.out.println(LottoMessage.INPUT_BONUS_NUMBER.getText());
        return Console.readLine();
    }

    public void close() {
        Console.close();
    }
}
