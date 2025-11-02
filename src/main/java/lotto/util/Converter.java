package lotto.util;

import lotto.exception.ErrorMessage;

public class Converter {
    public int convertToInteger(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INPUT_ERROR.toString());
        }
    }
}
