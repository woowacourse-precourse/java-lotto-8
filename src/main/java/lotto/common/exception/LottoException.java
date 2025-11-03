package lotto.common.exception;

public enum LottoException {
    WRONG_NUMBER_FORMAT("올바른 숫자 형식이 아닙니다.");

    LottoException(String message) {
        this.exceptionMessage = message;
    }

    private final String exceptionMessage;

    public IllegalArgumentException makeException() {
        return new IllegalArgumentException(exceptionMessage);
    }
}
