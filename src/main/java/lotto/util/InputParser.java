package lotto.util;

import lotto.exception.InvalidNumberInputException;

public class InputParser {
    private InputParser() {
    }

    public static int toInt(String input) {
        try {
            return Integer.parseInt(input);
        }catch (NumberFormatException e) {
            throw new InvalidNumberInputException();
        }
    }
}
