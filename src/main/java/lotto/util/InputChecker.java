package lotto.util;

import static lotto.message.ExceptionMessage.EMPTY_EXCEPTION_MESSAGE;

public class InputChecker {
    public static void isEmpty(String input) {
        if (input.isEmpty()) {
            throw new IllegalArgumentException(EMPTY_EXCEPTION_MESSAGE.getMessage());
        }
    }
}
