package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.util.Validator;

public class InputView {
    public class MessageConstants {
        private MessageConstants() {}
        public static final String INPUT_PURCHASE_AMOUNT = "구입금액을 입력해 주세요.";
    }

    public static int readPurchaseAmount() {
        System.out.println(MessageConstants.INPUT_PURCHASE_AMOUNT);
        String input = Console.readLine();
        return Validator.validatePurchaseAmount(input);
    }
}
