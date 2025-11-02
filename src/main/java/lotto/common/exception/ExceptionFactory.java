package lotto.common.exception;

import static lotto.common.constants.ErrorMessage.ERROR_PREFIX;

public final class ExceptionFactory {

    private ExceptionFactory() {
    }

    public static IllegalArgumentException illegalArgumentException(String message) {
        return new IllegalArgumentException(ERROR_PREFIX + message);
    }
}
