package lotto.util;

import lotto.exception.ErrorCode;

public final class IntParser {

    private IntParser() {
    }

    public static int parse(String string) {
        try {
            return Integer.parseInt(string);
        } catch (NumberFormatException e) {
            throw new NumberFormatException(ErrorCode.INVALID_NUMBER_FORMAT.getMessage());
        }
    }
}
