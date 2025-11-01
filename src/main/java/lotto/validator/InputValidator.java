package lotto.validator;

import static lotto.constant.Message.Error.InputValidator.EMPTY_INPUT;
import static lotto.constant.Message.Error.InputValidator.NOT_INTEGER;

import lotto.util.StringUtil;

public final class InputValidator {

    private InputValidator() {
    }

    public static void validateNotEmpty(String input) {
        if (!StringUtil.hasText(input)) {
            throw new IllegalArgumentException(EMPTY_INPUT);
        }
    }

    public static void validateIsInteger(String input) {
        validateNotEmpty(input);
        try {
            Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(NOT_INTEGER);
        }
    }
}
