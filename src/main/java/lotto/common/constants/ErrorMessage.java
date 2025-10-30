package lotto.common.constants;

public final class ErrorMessage {

    public static final String ERROR_PREFIX = "[ERROR] ";
    public static final String ERROR_SIZE = "로또 번호는 6개여야 합니다.";
    public static final String ERROR_RANGE = "유효하지 않은 로또 번호입니다.";
    public static final String ERROR_DUPLICATED = "로또 번호는 중복될 수 없습니다.";
    public static final String ERROR_INPUT_NULL = "입력은 null이 될 수 없습니다.";
    public static final String ERROR_INPUT_BLANK = "빈 문자열은 불가능합니다.";
    public static final String ERROR_INPUT_NOT_INTEGER = "로또 번호는 정수만 가능합니다.";
    public static final String ERROR_INPUT_INTEGER_OVERFLOW = "정수 범위를 초과했습니다.";
    public static final String ERROR_INVALID_PURCHASE = "구입 금액은 천 원 단위여야 합니다.";
    public static final String ERROR_PURCHASE_NOT_ZERO = "구입 금액은 0원이 될 수 없습니다.";
    public static final String ERROR_PURCHASE_OVERFLOW = "구입 금액이 처리 가능한 범위를 초과했습니다.";

    private ErrorMessage () {}
}
