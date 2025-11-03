package lotto.util;

import static lotto.exception.ErrorMessageConstants.NOT_INTEGER;

public class IntegerParseUtils {

    public static int parseInt(String input) {
        int value;

        try {
            value = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(NOT_INTEGER);
        }

        return value;
    }
}
