package lotto.utils;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputValidator {
    private static final String DEFAULT_DELIMITER = ",";
    private static final String ERROR_TAG = "[ERROR]";
    private static final String SPACE = " ";

    private static final String BLANK_INPUT_ERROR = ERROR_TAG + SPACE + "입력값이 비어 있습니다.";
    private static final String NUMBER_ONLY_ERROR = ERROR_TAG + SPACE + "숫자만 입력해야 합니다.";
    private static final String INVALID_DELIMITER_ERROR = ERROR_TAG + SPACE + "올바른 구분자로 입력해야 합니다.";


    public static int parseInteger(String input) {
        validateNotBlank(input);
        return toInt(input);
    }

    public static List<Integer> parseIntegerList(String input) {
        validateNotBlank(input);
        List<String> tokens = splitByDelimiter(input);
        try {
            return tokens.stream()
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(NUMBER_ONLY_ERROR);
        }
    }

    public static List<String> splitByDelimiter(String input) {
        validateNotBlank(input);
        validateContainsDelimiter(input, DEFAULT_DELIMITER);
        return Arrays.stream(input.split(DEFAULT_DELIMITER))
                .map(String::trim)
                .filter(tokens -> !tokens.isEmpty())
                .toList();
    }

    private static int toInt(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(NUMBER_ONLY_ERROR);
        }
    }

    private static void validateNotBlank(String input) {
        if (isBlank(input)) {
            throw new IllegalArgumentException(BLANK_INPUT_ERROR);
        }
    }

    private static boolean isBlank(String input) {
        return input == null || input.trim().isEmpty();
    }

    private static void validateContainsDelimiter(String input, String delimiter) {
        if (!input.contains(delimiter)) {
            throw new IllegalArgumentException(INVALID_DELIMITER_ERROR);
        }
    }
}
