package lotto.exception;

public enum ErrorCode {
    // MONEY
    INVALID_MONEY_POSITIVE("구입 금액은 0보다 커야 합니다."),
    INVALID_MONEY_UNIT("구입 금액은 1,000원 단위여야 합니다.");

    private final String message;

    ErrorCode(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
