package lotto.util;

import lotto.constants.ErrorMessage;

public final class InputValidator {

    private static final String NUMERIC_REGEX = "\\d+";

    private InputValidator() {
    }

    public static void validatePurchaseAmountFormat(String input) {
        validateIsNotBlank(input);
        validateIsNumeric(input);
    }

    private static void validateIsNotBlank(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_PREFIX + ErrorMessage.INPUT_IS_BLANK);
        }
    }

    private static void validateIsNumeric(String input) {
        if (!input.matches(NUMERIC_REGEX)) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_PREFIX + ErrorMessage.INPUT_NOT_NUMERIC);
        }
    }
}