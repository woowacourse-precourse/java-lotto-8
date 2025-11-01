package lotto;

public enum ErrorMessage {
    LOTTO_INVALID_SIZE("로또 번호는 6개여야 합니다."),
    LOTTO_DUPLICATED_NUMBER("로또 번호는 중복될 수 없습니다."),
    LOTTO_INVALID_RANGE("로또 번호는 1부터 45 사이의 숫자여야 합니다."),
    PURCHASE_INVALID_AMOUNT("구입 금액은 1,000원 단위로 입력해야 합니다."),
    INPUT_INVALID_FORMAT("입력 형식이 올바르지 않습니다."),
    INPUT_INVALID_NUMBER("숫자를 입력해야 합니다.");

    private static final String PREFIX = "[ERROR] ";
    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return PREFIX + message;
    }
}

