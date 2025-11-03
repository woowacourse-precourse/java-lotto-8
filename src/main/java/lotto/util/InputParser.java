package lotto.util;

import lotto.constant.Message;

import java.util.Arrays;
import java.util.List;

public class InputParser {

    private static final String DELIMITER = ",";

    public static int parseAmount(String input) {
        validateNotEmpty(input);
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(Message.ERROR_INVALID_NUMBER);
        }
    }

    public static List<Integer> parseNumbers(String input) {
        validateNotEmpty(input);
        validateNoTrailingDelimiter(input);
        try {
            return Arrays.stream(input.split(DELIMITER))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .toList();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(Message.ERROR_INVALID_NUMBER);
        }
    }

    private static void validateNoTrailingDelimiter(String input) {
        if (input.trim().endsWith(DELIMITER)) {
            throw new IllegalArgumentException(Message.ERROR_INVALID_NUMBER);
        }
    }

    private static void validateNotEmpty(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException(Message.ERROR_INVALID_NUMBER);
        }
    }
}
