package lotto.util;

import static lotto.constant.ErrorMessage.NOT_NUMBER;
import static lotto.constant.ErrorMessage.NOT_POSITIVE_NUMBER;

public final class NumberUtils {

    private NumberUtils() {}

    public static int parsePositiveInt(String str) {
        try {
            int number = Integer.parseInt(str.strip());
            if (number <= 0) {
                throw new IllegalArgumentException(NOT_POSITIVE_NUMBER.getMessage());
            }
            return number;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(NOT_NUMBER.getMessage());
        }
    }
}
