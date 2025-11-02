package lotto.model;

public enum LottoError {
    INVALID_PURCHASE_AMOUNT_FORMAT("[ERROR] 구입 금액은 숫자여야 합니다."),
    INVALID_PURCHASE_AMOUNT_UNIT("[ERROR] 구입 금액은 1,000원 단위여야 합니다."),
    INVALID_PURCHASE_AMOUNT_MINIMUM("[ERROR] 구입 금액은 1,000원 이상이어야 합니다.");

    private final String message;

    LottoError(String message) {
        this.message = message;
    }

    public IllegalArgumentException toException() {
        return new IllegalArgumentException(message);
    }
}
