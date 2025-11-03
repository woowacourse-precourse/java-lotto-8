package lotto.constant;

public final class ErrorMessage {
    public static final String ERROR_PRE_MESSAGE = "[ERROR] ";

    private ErrorMessage() {
    }

    public static final String INPUT_CANNOT_BE_BLANK = ERROR_PRE_MESSAGE + "입력값은 비어있거나 공백만으로 이루어질 수 없습니다.";
    public static final String INVALID_NUMBER_FORMAT = ERROR_PRE_MESSAGE + "지원하지 않는 숫자 형태입니다.";
    public static final String INVALID_LOTTO_COUNT = ERROR_PRE_MESSAGE + "로또 번호는 6개여야 합니다.";
    public static final String DUPLICATE_LOTTO_NUMBER = ERROR_PRE_MESSAGE + "로또 번호에 중복된 숫자가 있을 수 없습니다.";
    public static final String INVALID_LOTTO_RANGE = ERROR_PRE_MESSAGE + "로또 번호는 1부터 45 사이의 숫자여야 합니다.";
    public static final String DUPLICATE_BONUS_NUMBER = ERROR_PRE_MESSAGE + "당첨 번호와 보너스 번호가 중복되어있습니다.";
    public static final String INVALID_PURCHASE_AMOUNT_NON_NEGATIVE = ERROR_PRE_MESSAGE + "구매 금액은 양수여야 합니다.";
    public static final String INVALID_PURCHASE_AMOUNT_UNIT = ERROR_PRE_MESSAGE + "구매 금액은 %s원 단위여야 합니다.";
    public static final String INVALID_LOTTO_ORDER = ERROR_PRE_MESSAGE + "로또 번호는 오름차순으로 정렬되어야 합니다.";
}
