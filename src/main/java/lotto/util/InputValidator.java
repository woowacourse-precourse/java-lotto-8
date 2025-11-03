package lotto.util;

import lotto.constants.ErrorMessage;

import java.util.Arrays;

public final class InputValidator {

    private static final String NUMERIC_REGEX = "\\d+";

    private InputValidator() {
    }

    public static void validatePurchaseAmountFormat(String input) {
        validateIsNotBlank(input);
        validateIsNumeric(input);
    }

    public static void validateWinningNumbersFormat(String input) {
        validateIsNotBlank(input);
        validateNoTrailingSeparator(input);

        String[] parts = input.split(LottoConverter.SEPARATOR);

        validateNoBlankParts(parts);
        validatePartsAreNumeric(parts);
    }

    public static void validateBonusNumberFormat(String input) {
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

    private static void validateNoTrailingSeparator(String input) {
        if (input.endsWith(LottoConverter.SEPARATOR)) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_PREFIX + ErrorMessage.WINNING_NUMBERS_INVALID_FORMAT);
        }
    }

    private static void validatePartsAreNumeric(String[] parts) {
        for (String part : parts) {
            if (!part.trim().matches(NUMERIC_REGEX)) {
                throw new IllegalArgumentException(ErrorMessage.ERROR_PREFIX + ErrorMessage.INPUT_NOT_NUMERIC);
            }
        }
    }

    private static void validateNoBlankParts(String[] parts) {
        if (Arrays.stream(parts).anyMatch(String::isBlank)) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_PREFIX + ErrorMessage.WINNING_NUMBERS_INVALID_FORMAT);
        }
    }
}