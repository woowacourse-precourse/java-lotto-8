package lotto.ui;

import lotto.util.ErrorMessage;

public class BonusNumberParser {

    public static int parse(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException(ErrorMessage.EMPTY_INPUT.getMessage());
        }
        if (!input.matches("\\d+")) {
            throw new IllegalArgumentException(ErrorMessage.NOT_NUMBER.getMessage());
        }

        return Integer.parseInt(input);
    }
}
