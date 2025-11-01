package lotto.exception;

public enum ErrorMessage {
    MONEY_NOT_NUMBER("[ERROR] 구입 금액은 숫자여야 합니다."),
    MONEY_BELOW_MINIMUM("[ERROR] 구입 금액은 1,000원 이상이어야 합니다."),
    MONEY_NOT_MULTIPLE_OF_UNIT("[ERROR] 구입 금액은 1,000원 단위로 입력해야 합니다."),
    INVALID_LOTTO_QUANTITY("[ERROR] 발행할 로또 수량은 1개 이상이어야 합니다.");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String message() {
        return message;
    }
}

