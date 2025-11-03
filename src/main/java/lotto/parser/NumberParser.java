package lotto.parser;

import lotto.global.constant.message.ErrorMessage;

public class NumberParser {
    public static int parse(String input) {
        validate(input);
        return Integer.parseInt(input);
    }

    private static void validate(String input) {
        validateNotEmpty(input);
        validateNumeric(input);
    }

    private static void validateNotEmpty(String input) {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException(ErrorMessage.EMPTY_INPUT.getText());
        }
    }

    private static void validateNumeric(String input) {
        if (!isDigits(input)) {
            throw new IllegalArgumentException(ErrorMessage.NON_NUMERIC_INPUT.getText());
        }
    }

    private static boolean isDigits(String input) {
        return input.chars().allMatch(Character::isDigit);
    }
}
