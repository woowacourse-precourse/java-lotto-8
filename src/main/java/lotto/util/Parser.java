package lotto.util;

import java.util.Arrays;
import java.util.List;
import lotto.exception.LottoErrorType;

public class Parser {
    public static int getInteger(String input) {
        return parseInt(input);
    }

    public static List<Integer> getIntegers(String input, String delimiter) {
        return Arrays.stream(input.split(delimiter))
                .map(Parser::parseInt)
                .toList();
    }

    private static int parseInt(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw LottoErrorType.INPUT_NUMBER_FORMAT.makeException();
        }
    }
}