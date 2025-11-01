package lotto.util;

import static lotto.constant.Message.Error.NumberUtil.NOT_INTEGER;

public final class NumberUtil {

    private NumberUtil() {
    }

    public static int parseInt(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(NOT_INTEGER);
        }
    }
}
