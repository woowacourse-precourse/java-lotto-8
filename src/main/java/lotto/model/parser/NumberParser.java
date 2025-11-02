package lotto.model.parser;

import java.util.List;
import java.util.stream.Stream;
import lotto.exception.NotNumberException;

public class NumberParser {
    private static final String DELIMITER = ",";

    public static List<Integer> parseNumbers(String input) {
        try {
            return Stream.of(input.split(DELIMITER))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .toList();
        } catch (NumberFormatException e) {
            throw new NotNumberException();
        }
    }

    public static int parseNumber(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new NotNumberException();
        }
    }
}
