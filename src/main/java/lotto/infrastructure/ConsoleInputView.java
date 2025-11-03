package lotto.infrastructure;

import camp.nextstep.edu.missionutils.Console;
import lotto.application.InputValidator;

import java.util.List;

public class ConsoleInputView {
    private static final String PURCHASE_AMOUNT_MESSAGE = "구입금액을 입력해 주세요.";
    private static final String WINNING_NUMBERS_MESSAGE = "당첨 번호를 입력해 주세요.";
    private static final String BONUS_NUMBER_MESSAGE = "보너스 번호를 입력해 주세요.";

    public int getPurchaseAmount() {
        System.out.println(PURCHASE_AMOUNT_MESSAGE);
        String input = Console.readLine();
        return InputValidator.parsePurchaseAmount(input);
    }

    public List<Integer> getWinningNumbers() {
        System.out.println(WINNING_NUMBERS_MESSAGE);
        String input = Console.readLine();
        return InputValidator.parseWinningNumbers(input);
    }

    public int getBonusNumber() {
        System.out.println(BONUS_NUMBER_MESSAGE);
        String input = Console.readLine();
        return InputValidator.parseBonusNumber(input);
    }
}

