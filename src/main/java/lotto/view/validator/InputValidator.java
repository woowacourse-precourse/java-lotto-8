package lotto.view.validator;

import lotto.global.error.ErrorMessages;

public class InputValidator {
    private static final String DIGIT_ONLY_REGEX = "\\d+";

    public static void validate(String input) {
        validateNotNullOrEmpty(input);
        validateOnlyNumeric(input);
    }

    private static void validateNotNullOrEmpty(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(
                    ErrorMessages.INPUT_NULL_OR_EMPTY.getMessage());
        }
    }

    private static void validateOnlyNumeric(String input) {
        if (!input.matches(DIGIT_ONLY_REGEX)) {
            throw new IllegalArgumentException(
                    ErrorMessages.INPUT_NUMERIC_INVALID.getMessage());
        }
    }
}
