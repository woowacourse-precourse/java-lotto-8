package lotto.presentation;

import java.util.List;
import lotto.exception.InvalidNumberInputException;

public class InputParser {
    private InputParser() {
    }

    public static int toInt(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new InvalidNumberInputException();
        }
    }

    public static List<Integer> toInts(List<String> input) {
        return input.stream().map(InputParser::toInt).toList();
    }
}
