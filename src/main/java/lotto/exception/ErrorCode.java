package lotto.exception;

public enum ErrorCode {

    INVALID_LOTTO_NUMBER_COUNT("로또 번호는 6개여야 합니다."),
    LOTTO_NUMBER_NOT_IN_RANGE("로또 번호는 1부터 45 사이의 숫자여야 합니다."),
    DUPLICATED_LOTTO_NUMBERS("로또 번호에 중복이 발생했습니다.");

    public final String message;

    ErrorCode(String message) {
        this.message = message;
    }

    public String getMessage() {
        return "[ERROR] " + this.message;
    }
}
