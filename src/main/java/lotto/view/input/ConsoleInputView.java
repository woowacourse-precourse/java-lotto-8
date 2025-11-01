package lotto.view.input;

import static camp.nextstep.edu.missionutils.Console.readLine;
import static lotto.constant.Message.Input.PURCHASE_AMOUNT;

import lotto.validator.InputValidator;

public class ConsoleInputView implements InputView {

    @Override
    public int readPurchaseAmount() {
        System.out.println(PURCHASE_AMOUNT);
        String input = readLine().trim();
        InputValidator.validateIsInteger(input);
        return Integer.parseInt(input);
    }
}
