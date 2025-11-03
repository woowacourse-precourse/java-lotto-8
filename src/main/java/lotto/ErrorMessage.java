package lotto;

public enum ErrorMessage {
    AMOUNT_NOT_NUMERIC("구입 금액은 양의 정수형태여야 합니다."),
    AMOUNT_INVALID_UNIT("구입 금액은 " + LottoConstants.LOTTO_PRICE + "원 단위여야 합니다."),
    AMOUNT_NOT_POSITIVE("금액은 0원 보다 작을 수 없습니다.");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
