package lotto.constants;

public final class ErrorMessage {

    public static final String ERROR_PREFIX = "[ERROR] ";

    // 입력 공통
    public static final String INPUT_IS_BLANK = "입력이 비어있습니다.";
    public static final String INPUT_NOT_NUMERIC = "숫자가 아닌 값이 포함되어 있습니다.";

    public static final String WINNING_NUMBERS_INVALID_FORMAT = "입력 형식이 올바르지 않습니다. (쉼표 중복, 공백 등)";

    // 구입 금액
    public static final String AMOUNT_NOT_POSITIVE = "구입 금액은 0보다 커야 합니다.";
    public static final String AMOUNT_NOT_DIVISIBLE =
            "구입 금액은 " + LottoGameConstants.LOTTO_PRICE + "원 단위여야 합니다.";

    // 로또 번호
    public static final String NUMBERS_COUNT_INVALID =
            "로또 번호는 " + LottoGameConstants.LOTTO_NUMBER_COUNT + "개여야 합니다.";
    public static final String NUMBERS_OUT_OF_RANGE =
            "로또 번호는 " + LottoGameConstants.LOTTO_NUMBER_MIN + "부터 " + LottoGameConstants.LOTTO_NUMBER_MAX + " 사이여야 합니다.";
    public static final String NUMBERS_DUPLICATED = "로또 번호에 중복된 숫자가 있습니다.";

    // 보너스 번호
    public static final String BONUS_NUMBER_DUPLICATED = "보너스 번호가 당첨 번호와 중복됩니다.";

    private ErrorMessage() {
    }
}