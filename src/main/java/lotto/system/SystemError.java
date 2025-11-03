package lotto.system;

import lotto.base_error.BaseError;

public class SystemError extends BaseError {
    public static final String OVER_RANGE_NUMBER_MESSAGE = "입력된 수가 올바르지 않습니다.";

    public SystemError(String message, Object... args) {
        super(message, args);
    }
}
