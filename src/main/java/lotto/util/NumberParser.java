package lotto.util;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import lotto.exception.ErrorMessage;

public final class NumberParser {

    private static final Pattern ONLY_DIGIT_OR_COMMA = Pattern.compile("^[0-9,\\s]+$");

    private NumberParser() {}

    public static int toInt(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(ErrorMessage.EMPTY_INPUT.message());
        }

        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_NUMBER_FORMAT.message());
        }
    }

    public static List<Integer> parse(String input) {
        validateNotBlank(input);
        validateCommaSeparated(input);

        String[] tokens = input.split(",");
        List<Integer> result = new ArrayList<>();

        for (String token : tokens) {
            String trimmed = token.trim();
            validateNotEmptyToken(trimmed);
            result.add(parseInt(trimmed));
        }
        return result;
    }

    private static void validateNotBlank(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(ErrorMessage.EMPTY_INPUT.message());
        }
    }

    private static void validateCommaSeparated(String input) {
        if (!ONLY_DIGIT_OR_COMMA.matcher(input).matches()) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_INPUT_FORMAT.message());
        }
    }

    private static void validateNotEmptyToken(String token) {
        if (token.isEmpty()) {
            throw new IllegalArgumentException(ErrorMessage.EMPTY_INPUT.message());
        }
    }

    private static int parseInt(String token) {
        try {
            return Integer.parseInt(token);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_NUMBER_FORMAT.message());
        }
    }
}
