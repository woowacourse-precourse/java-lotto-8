package lotto.util;

import lotto.base_error.BaseError;

public class ParserError extends BaseError {
    public static final String NOT_VALID_FORMAT = "잘못된 입력 형식입니다. 빈 숫자 항목이 포함되어 있습니다.";

    public ParserError(String message, Object... args) {
        super(message, args);
    }
}
