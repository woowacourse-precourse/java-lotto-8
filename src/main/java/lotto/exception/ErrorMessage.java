package lotto.exception;

public enum ErrorMessage {
    // 공통
    EMPTY_INPUT("입력은 공란일 수 없습니다."),
    INVALID_NUMBER_FORMAT("올바르지 않은 숫자 형식입니다."),

    // 로또 관련,
    INVALID_LOTTO_NUMBER_COUNT("로또 번호는 6개여야 합니다."),
    DUPLICATED_LOTTO_NUMBER("로또 번호는 중복될 수 없습니다."),
    INVALID_LOTTO_NUMBER_RANGE("로또 숫자는 1~45 사이여야 합니다."),

    // 보너스 숫자 관련
    INVALID_BONUS_NUMBER_RANGE("보너스 숫자는 1~45 사이여야 합니다."),
    BONUS_NUMBER_DUPLICATED_WINNING_NUMBER("보너스 숫자는 당첨 숫자와 중복될 수 없습니다."),

    //금액 관련
    INVALID_AMOUNT_VALUE("구입 금액은 양수이며 1,000의 배수여야 합니다."),
    EXCEED_MAX_AMOUNT("구매 최대 금액은 100,000원 입니다."),
    ;


    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
