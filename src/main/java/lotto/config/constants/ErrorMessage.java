package lotto.config.constants;

public final class ErrorMessage {

    private ErrorMessage() {}

    public static final String ERROR_PREFIX = "[ERROR] ";

    public static final String ERROR_LOTTO_SIZE = "로또 번호는 6개여야 합니다.";
    public static final String ERROR_LOTTO_DUPLICATE = "로또 번호는 중복될 수 없습니다.";
    public static final String ERROR_LOTTO_NUMBER_RANGE = "로또 번호는 1부터 45 사이의 숫자여야 합니다.";

    public static final String ERROR_BONUS_DUPLICATE = "보너스 번호는 당첨 번호와 중복될 수 없습니다.";

    public static final String ERROR_PURCHASE_AMOUNT_POSITIVE = "구입 금액은 0보다 커야 합니다.";
    public static final String ERROR_PURCHASE_AMOUNT_UNIT = "구입 금액은 로또 금액(" + LottoConstants.LOTTO_PRICE + "원) 단위여야 합니다.";

    public static final String ERROR_NOT_A_NUMBER = "입력 값은 숫자여야 합니다.";
    public static final String ERROR_INVALID_WINNING_NUMBERS_FORMAT = "당첨 번호 입력 형식이 잘못되었습니다.";

    public static final String ERROR_UNDEFINED_RANK = "정의되지 않은 당첨 등급입니다.";
}
