package lotto.global.error;


public enum ErrorMessages {

    // lotto validator 에러 메세지
    LOTTO_NULL_OR_EMPTY("로또는 비어있을 수 없습니다."),
    LOTTO_NUMBER_SIZE_INVALID("로또 번호는 6개여야 합니다."),
    LOTTO_NUMBER_DUPLICATED("로또 번호 사이에 중복은 없어야 합니다."),
    LOTTO_NUMBER_OUT_OF_RANGE("로또 번호는 1부터 45 사이여야 합니다."),

    // lottos validator 에러 메세지
    LOTTOS_NULL_OR_EMPTY("최소 한 개 이상의 로또가 필요합니다."),

    // winningNumbers validator 에러 메세지
    BONUS_NULL_OR_EMPTY("로또는 비어있을 수 없습니다."),
    BONUS_NUMBER_OUT_OF_RANGE("보너스 번호는 1부터 45 사이여야 합니다."),
    BONUS_NUMBER_DUPLICATED("보너스 번호는 당첨 번호와 중복될 수 없습니다."),

    // purchaseAmount validator 에러 메세지
    PURCHASE_AMOUNT_NUMBER_RANGE_INVALID("구입 금액은 양수여야 합니다."),
    PURCHASE_AMOUNT_UNIT_INVALID("구입 금액은 1000원 단위여야 합니다."),

    // Input validator 에러 메세지
    INPUT_NULL_OR_EMPTY("입력값이 비어있습니다."),
    INPUT_NUMERIC_INVALID("숫자만 입력할 수 있습니다.");

    private static final String PREFIX = "[ERROR] ";

    private final String message;

    ErrorMessages(String message) {
        this.message = message;
    }

    public String getMessage() {
        return PREFIX + message;
    }
}
