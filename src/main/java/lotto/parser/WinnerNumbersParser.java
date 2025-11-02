package lotto.parser;

import java.util.Arrays;
import java.util.List;

public class WinnerNumbersParser {
    private static final String DELIMITER = ",";

    public static List<Integer> parse(String input) {
        validateNotEmpty(input);
        return splitTextByDelimiter(input).stream()
                .peek(WinnerNumbersParser::validateNumeric)
                .map(Integer::parseInt)
                .toList();
    }

    private static List<String> splitTextByDelimiter(String input) {
        return Arrays.stream(input.split(DELIMITER))
                .map(String::trim)
                .toList();
    }

    private static void validateNotEmpty(String input) {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 입력값은 비어있지 않아야 합니다.");
        }
    }

    private static void validateNumeric(String element) {
        if (!isDigits(element)) {
            throw new IllegalArgumentException("[ERROR] 입력값은 정수여야 합니다.");
        }
    }

    private static boolean isDigits(String element) {
        return !element.isBlank() && element.chars().allMatch(Character::isDigit);
    }
}
