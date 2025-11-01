package lotto.util;

import java.util.regex.Pattern;

public final class Validator {

    private static final String NUMERIC_PATTERN = "^\\d+$";

    private Validator() {
    }

    public static void validatePurchaseMoney(String input) {
        validateEmptyOrNull(input);
        validateValidPattern(input);
    }

    private static void validateEmptyOrNull(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 입력값이 비어있거나 공백입니다.");
        }
    }

    private static void validateValidPattern(String input) {
        if (!Pattern.matches(NUMERIC_PATTERN, input)) {
            throw new IllegalArgumentException("[ERROR] 숫자가 아닌 다른 값이 입력되었습니다.");
        }
    }
}
