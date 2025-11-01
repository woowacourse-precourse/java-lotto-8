package lotto.util;

import static lotto.exception.ErrorMessageConstants.INVALID_LOTTO_PRICE_FORMAT;

public class IntegerParseUtils {

    public static int parseInt(String input) {
        int value;

        try {
            value = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(INVALID_LOTTO_PRICE_FORMAT);
        }

        return value;
    }
}
