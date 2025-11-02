package lotto;

public class ExceptionMessage {
    public static final String INVALID_PURCHASE_AMOUNT_FORMAT = "[ERROR] 구입금액은 숫자만 입력할 수 있습니다.";
    public static final String INVALID_NEGATIVE_PURCHASE_AMOUNT = "[ERROR] 구입금액은 음수일 수 없습니다.";
    public static final String BELOW_MINIMUM_PURCHASE_AMOUNT = "[ERROR] 최소 구입금액은 1,000원입니다.";
    public static final String ABOVE_MAXIMUM_PURCHASE_AMOUNT = "[ERROR] 최대 구입금액은 200,000원입니다.";
    public static final String NON_THOUSAND_UNIT_AMOUNT = "[ERROR] 구입금액은 1,000원 단위로 입력하여야 합니다.";
    public static final String INVALID_WINNING_NUMBER_FORMAT = "[ERROR] 당첨 번호는 숫자와 구분자(,)로 입력하여야 합니다.";
    public static final String INVALID_LOTTO_NUMBER_COUNT = "[ERROR] 번호의 개수는 6개여야 합니다.";
    public static final String DUPLICATED_LOTTO_NUMBER = "[ERROR] 번호는 중복될 수 없습니다.";
    public static final String INVALID_LOTTO_NUMBER_RANGE = "[ERROR] 번호는 1~45 사이의 숫자만 허용됩니다.";
    public static final String INVALID_BONUS_NUMBER_FORMAT = "[ERROR] 보너스 번호는 숫자만 입력할 수 있습니다.";
    public static final String INVALID_BONUS_NUMBER_RANGE = "[ERROR] 보너스 번호는 1~45 사이의 숫자만 유효합니다.";
    public static final String DUPLICATED_BONUS_NUMBER = "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.";

    private ExceptionMessage() {}
}
