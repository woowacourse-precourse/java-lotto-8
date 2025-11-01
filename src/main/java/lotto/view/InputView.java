package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.util.ViewMessages;

public class InputView {

    public String enterLottoAmount() {
        System.out.println(ViewMessages.ENTER_LOTTO_PURCHASE_AMOUNT.get());
        return Console.readLine();
    }
}
