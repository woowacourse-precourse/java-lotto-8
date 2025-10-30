package lotto.enums;

public enum ErrorMessages {
    LOTTO_NUMBER_RANGE("로또 번호는 1부터 45 사이의 숫자여야 합니다.");

    private static final String PREFIX = "[ERROR] ";
    private final String message;

    ErrorMessages(String message) {
        this.message = PREFIX + message;
    }

    public String getMessage() {
        return message;
    }
}
