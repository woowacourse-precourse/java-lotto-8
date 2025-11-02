package lotto.parser;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import lotto.constant.ErrorMessage;

public class InputParser {
    
    public static List<Integer> parseWinningNumbers(String input) {
        validateInput(input);
        validateCommaCount(input);
        return parseNumberList(input);
    }
    
    private static void validateCommaCount(String input) {
        long commaCount = input.chars().filter(ch -> ch == ',').count();
        if (commaCount != 5) {
            throw new IllegalArgumentException(ErrorMessage.INPUT_WINNING_FORMAT.getMessage());
        }
    }
    
    public static int parseBonusNumber(String input) {
        validateInput(input);
        return parseSingleNumber(input.strip());
    }

    public static int parsePayment(String input) {
        validateInput(input);
        return parseSingleNumber(input.strip());
    }
    
    private static void validateInput(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(ErrorMessage.INPUT_EMPTY.getMessage());
        }
    }

    private static List<Integer> parseNumberList(String input) {
        return Arrays.stream(input.split(","))
                .map(String::strip)
                .map(InputParser::parseSingleNumber)
                .collect(Collectors.toList());
    }

    private static int parseSingleNumber(String value) {
        validateNotBlank(value);
        return parseInteger(value);
    }
    
    private static void validateNotBlank(String value) {
        if (value.isBlank()) {
            throw new IllegalArgumentException(ErrorMessage.INPUT_INVALID_FORMAT.getMessage());
        }
    }
    
    private static int parseInteger(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INPUT_INVALID_NUMBER.getMessage());
        }
    }
}

