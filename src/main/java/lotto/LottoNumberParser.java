package lotto;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class LottoNumberParser {

    private LottoNumberParser() {
    }

    public static List<Integer> parse(String input) {
        validateInput(input);
        return parseNumbers(input);
    }

    private static void validateInput(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(ErrorMessage.INPUT_INVALID_FORMAT.getMessage());
        }
    }

    private static List<Integer> parseNumbers(String input) {
        return Arrays.stream(input.split(","))
                .map(String::strip)
                .map(LottoNumberParser::parseNumber)
                .collect(Collectors.toList());
    }

    private static int parseNumber(String value) {
        validateNumber(value);
        validateNumeric(value);
        return Integer.parseInt(value);
    }

    private static void validateNumber(String value) {
        if (value.isBlank()) {
            throw new IllegalArgumentException(ErrorMessage.INPUT_INVALID_FORMAT.getMessage());
        }
    }

    private static void validateNumeric(String value) {
        if (!isNumeric(value)) {
            throw new IllegalArgumentException(ErrorMessage.INPUT_INVALID_NUMBER.getMessage());
        }
    }

    private static boolean isNumeric(String value) {
        for (char c : value.toCharArray()) {
            if (!Character.isDigit(c)) {
                return false;
            }
        }
        return true;
    }
}

