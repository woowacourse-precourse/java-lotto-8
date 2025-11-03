package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import javax.swing.text.View;
import lotto.util.ViewMessages;

public class InputView {

    public String enterLottoAmount() {
        System.out.println(ViewMessages.ENTER_LOTTO_PURCHASE_AMOUNT.get());
        return Console.readLine();
    }

    public String enterLottoWinningNumbers() {
        System.out.println(ViewMessages.ENTER_LOTTO_WINNING_NUMBERS.get());
        return Console.readLine();
    }

    public String enterBonusNumber() {
        System.out.println(ViewMessages.ENTER_BONUS_NUMBER.get());
        return Console.readLine();
    }
}
