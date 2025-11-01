package lotto.util;

public enum ViewMessages {

    ENTER_LOTTO_PURCHASE_AMOUNT("구입금액을 입력해 주세요."),
    ;

    private final String message;

    ViewMessages(String message) {
        this.message = message;
    }

    public String get() {
        return message;
    }
}
