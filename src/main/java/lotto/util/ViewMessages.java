package lotto.util;

public enum ViewMessages {

    ENTER_LOTTO_PURCHASE_AMOUNT("구입금액을 입력해 주세요."),
    ;

    private final String value;

    ViewMessages(String value) {
        this.value = value;
    }

    public String get() {
        return value;
    }
}
