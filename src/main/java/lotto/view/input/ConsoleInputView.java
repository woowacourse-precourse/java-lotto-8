package lotto.view.input;

import static camp.nextstep.edu.missionutils.Console.readLine;
import static lotto.constant.Message.Input.BONUS_NUMBER;
import static lotto.constant.Message.Input.PURCHASE_AMOUNT;
import static lotto.constant.Message.Input.WINNING_NUMBERS;

import lotto.util.NumberUtil;
import lotto.validator.InputValidator;

public class ConsoleInputView implements InputView {

    @Override
    public int readPurchaseAmount() {
        String input = readInput(PURCHASE_AMOUNT);
        return NumberUtil.parseInt(input);
    }

    @Override
    public String readWinningNumbers() {
        return readInput(WINNING_NUMBERS);
    }

    @Override
    public int readBonusNumber() {
        String input = readInput(BONUS_NUMBER);
        return NumberUtil.parseInt(input);
    }

    private String readInput(String message) {
        System.out.println(message);
        String input = readLine().trim();
        InputValidator.validateNotEmpty(input);
        return input;
    }
}
