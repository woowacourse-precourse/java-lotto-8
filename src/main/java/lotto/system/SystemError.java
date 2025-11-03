package lotto.system;

import lotto.base_error.BaseError;

public class SystemError extends BaseError {
    public static final String OVER_RANGE_NUMBER_MESSAGE = "입력된 숫자가 허용 범위를 넘어섰습니다.";

    public SystemError(String message, Object... args) {
        super(message, args);
    }

}
