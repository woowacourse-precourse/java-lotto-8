package lotto.common.exception;

public enum LottoException {
    WRONG_NUMBER_FORMAT("올바른 숫자 형식이 아닙니다."),
    DUPLICATE_NUMBERS("보너스 넘버에 중복된 숫자가 포함됩니다.");


    LottoException(String message) {
        this.exceptionMessage = message;
    }

    private final String exceptionMessage;

    public IllegalArgumentException makeException() {
        return new IllegalArgumentException(exceptionMessage);
    }
}
