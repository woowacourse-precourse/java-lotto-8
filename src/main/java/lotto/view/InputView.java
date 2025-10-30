package lotto.view;

import static lotto.common.constants.ViewMessage.MESSAGE_INPUT_BONUS_NUMBER;
import static lotto.common.constants.ViewMessage.MESSAGE_INPUT_PURCHASE_AMOUNT;
import static lotto.common.constants.ViewMessage.MESSAGE_INPUT_WINNING_NUMBERS;

import camp.nextstep.edu.missionutils.Console;
import lotto.common.util.NumberParser;

import java.util.List;

public class InputView {

    public int inputPurchaseAmount() {
        System.out.println(MESSAGE_INPUT_PURCHASE_AMOUNT);
        return NumberParser.parseInt(Console.readLine());
    }

    public List<Integer> inputWinningNumbers() {
        System.out.println(MESSAGE_INPUT_WINNING_NUMBERS);
        return NumberParser.parseNumbers(Console.readLine());
    }

    public int inputBonusNumber() {
        System.out.println();
        System.out.println(MESSAGE_INPUT_BONUS_NUMBER);
        return NumberParser.parseInt(Console.readLine());
    }
}
