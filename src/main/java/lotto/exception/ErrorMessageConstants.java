package lotto.exception;

public class ErrorMessageConstants {

    public static final String ERROR_MESSAGE_PREFIX = "[ERROR]";

    public static final String INVALID_LOTTO_PRICE_FORMAT = ERROR_MESSAGE_PREFIX + "구입 금액은 Integer 범위의 숫자로만 구성되어야 합니다.";
    public static final String INVALID_LOTTO_PRICE_RANGE = ERROR_MESSAGE_PREFIX + "구입 금액은 1,000 ~ 50,000 이어야 합니다.";
    public static final String INVALID_LOTTO_PRICE_UNIT = ERROR_MESSAGE_PREFIX + "구입 금액은 1,000원 단위로만 입력 가능합니다.";
}
