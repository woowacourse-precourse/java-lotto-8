package lotto.util;

public class Validator {
    public class ErrorMessage {
        private ErrorMessage() {}
        public static final String NOT_A_NUMBER = "[ERROR] 잘못된 입력입니다. 숫자를 입력해 주세요.";
        public static final String NEGATIVE_NUMBER = "[ERROR] 구입 금액은 음수가 될 수 없습니다.";
    }

    public static int validatePurchaseAmount(String input) {
        try {
            int amount = Integer.parseInt(input);
            if (amount < 0) {
                throw new IllegalArgumentException(ErrorMessage.NEGATIVE_NUMBER);
            }
            return amount;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.NOT_A_NUMBER);
        }
    }
}
