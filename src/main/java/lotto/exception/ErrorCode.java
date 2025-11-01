package lotto.exception;

public enum ErrorCode {

    INVALID_LOTTO_NUMBER_COUNT("로또 번호는 6개여야 합니다.");

    public final String message;

    ErrorCode(String message) {
        this.message = message;
    }

    public String message() {
        return this.message;
    }
}
