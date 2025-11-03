package lotto.enums;

public enum ErrorMessages {
    PURCHASE_AMOUNT_NOT_NUMBER("로또 구입 금액은 양의 정수여야 합니다."),
    PURCHASE_AMOUNT_RANGE_ERROR("로또 구입 금액은 1,000원 이상 1,000,000,000원 미만의 정수여야 합니다."),
    UNITS_OF_LOTTO("로또는 1,000원 단위로만 구입할 수 있습니다."),
    WINNING_NUMBER_NOT_BLANK("당첨 번호는 빈 문자열일 수 없습니다."),
    WINNING_NUMBER_NOT_INTEGER("로또 당첨 번호는 정수여야 합나다."),
    WINNING_NUMBER_NOT_DUPLICATE("당첨 번호는 중복되지 않는 6개의 숫자여야 합니다."),
    BONUS_NUMBER_NOT_DUPLICATE("보너스 번호는 당첨 번호와 중복될 수 없습니다."),
    LOTTO_NUMBER_RANGE("로또 번호는 1부터 45 사이의 숫자여야 합니다."),
    ;

    private static final String PREFIX = "[ERROR] ";
    private final String message;

    ErrorMessages(String message) {
        this.message = PREFIX + message;
    }

    public String getMessage() {
        return message;
    }
}
