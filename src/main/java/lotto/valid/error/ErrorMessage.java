package lotto.valid.error;

public enum ErrorMessage {

    INVALID_AMOUNT("구입 금액은 1000원 단위의 양의 정수여야 합니다.");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String message() {
        return message;
    }

    public IllegalArgumentException exception() {
        return new IllegalArgumentException(message);
    }
}
