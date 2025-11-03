package lotto.constants;

public final class ErrorMessage {

    public static final String ERROR_PREFIX = "[ERROR] ";

    // 입력 공통
    public static final String INPUT_IS_BLANK = "입력이 비어있습니다.";
    public static final String INPUT_NOT_NUMERIC = "숫자가 아닌 값이 포함되어 있습니다.";

    // 구입 금액
    public static final String AMOUNT_NOT_POSITIVE = "구입 금액은 0보다 커야 합니다.";
    public static final String AMOUNT_NOT_DIVISIBLE =
            "구입 금액은 " + LottoGameConstants.LOTTO_PRICE + "원 단위여야 합니다.";

    private ErrorMessage() {
    }
}