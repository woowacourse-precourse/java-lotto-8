package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.util.Validator;
import java.util.List;

public class InputView {
    public class MessageConstants {
        private MessageConstants() {}
        public static final String INPUT_PURCHASE_AMOUNT = "구입금액을 입력해 주세요.";
        public static final String INPUT_WINNING_NUMBERS = "당첨 번호를 입력해 주세요.";
        public static final String INPUT_BONUS_NUMBER = "보너스 번호를 입력해 주세요.";
    }

    public static int readPurchaseAmount() {
        System.out.println(MessageConstants.INPUT_PURCHASE_AMOUNT);
        String input = Console.readLine();
        return Validator.validatePurchaseAmount(input);
    }

    public static List<Integer> readWinningNumbers() {
        System.out.println();
        System.out.println(MessageConstants.INPUT_WINNING_NUMBERS);
        String input = Console.readLine();
        return Validator.validateWinningNumbers(input);
    }

    public static int readBonusNumber(List<Integer> winningNumbers) {
        System.out.println();
        System.out.println(MessageConstants.INPUT_BONUS_NUMBER);
        String input = Console.readLine();
        return Validator.validateBonusNumber(input, winningNumbers);
    }

}
