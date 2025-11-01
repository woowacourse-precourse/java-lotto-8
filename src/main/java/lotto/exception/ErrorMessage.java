package lotto.exception;

public enum ErrorMessage {
    MONEY_LESS_THAN_STANDARD("금액은 1,000원 이상만 입력 가능합니다."),
    INVALID_NUMBER_INPUT("숫자를 입력해주세요.");

    private final String errorMessage;

    ErrorMessage(final String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public String getErrorMessage() {
        return "[ERROR] " + errorMessage;
    }
}
