package lotto.exception;

public enum LottoErrorMessage {

    INVALID_UNIT_OF_MONEY("금액은 1000원 단위여야 합니다."),
    TOO_LITTLE_MONEY("금액은 1000원 이상이어야 합니다.");

    private final String message;

    LottoErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return "[ERROR] " + this.message;
    }
}
