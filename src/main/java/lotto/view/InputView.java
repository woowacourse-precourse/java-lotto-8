package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.constant.LottoMessages;
import lotto.utils.InputValidator;
import lotto.utils.RetryHandler;

import java.util.List;

public class InputView {
    public int inputMoney() {
        System.out.println(LottoMessages.INPUT_MONEY_MESSAGE);
        return RetryHandler.retry(() -> InputValidator.parseInteger(Console.readLine()));
    }

    public List<Integer> inputWinningNumbers() {
        System.out.println(LottoMessages.INPUT_WINNING_NUMBER_MESSAGE);
        return RetryHandler.retry(() -> InputValidator.parseIntegerList(Console.readLine()));
    }

    public int inputBonusNumber() {
        System.out.println(LottoMessages.INPUT_BONUS_NUMBER_MESSAGE);
        return RetryHandler.retry(() -> InputValidator.parseInteger(Console.readLine()));
    }

    public void readClose() {
        Console.close();
    }
}
