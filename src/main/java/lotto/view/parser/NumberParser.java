package lotto.view.parser;

import lotto.constants.ErrorMessages;

public class NumberParser {
    private NumberParser() {}

    public static int parseInt(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessages.PARSE_INT_INVALID);
        }
    }
}
