package lotto.exception;

public final class ErrorMessage {
    public static final String ERROR_INVALID_LOTTO_NUMBER_RANGE = "[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.";

    public static final String ERROR_BONUS_NOT_NUMBER = "[ERROR] 보너스 번호는 숫자여야 합니다.";

    public static final String ERROR_LOTTO_NOT_NULL = "[ERROR] 로또 번호는 null일 수 없습니다.";
    public static final String ERROR_LOTTO_NOT_NUMBER = "[ERROR] 로또 번호는 숫자여야 합니다.";
    public static final String ERROR_LOTTO_INVALID_SIZE = "[ERROR] 로또 번호는 6개여야 합니다.";
    public static final String ERROR_LOTTO_DUPLICATE = "[ERROR] 로또 번호에 중복된 숫자가 있습니다.";

    public static final String ERROR_LOTTO_BONUS_DUPLICATE = "[ERROR] 보너스 번호가 당첨 번호와 중복됩니다.";

    public static final String ERROR_PURCHASE_AMOUNT_NOT_NUMBER = "[ERROR] 구입 금액은 숫자여야 합니다.";
    public static final String ERROR_PURCHASE_AMOUNT_NEGATIVE = "[ERROR] 구입 금액은 음수일 수 없습니다.";
    public static final String ERROR_INVALID_PURCHASE_AMOUNT = "[ERROR] 구입 금액은 1,000원 단위로 입력해야 합니다.";
}
