package lotto.util;

public enum ViewMessages {

    ENTER_LOTTO_PURCHASE_AMOUNT("구입금액을 입력해 주세요."),
    LOTTO_QUANTITY("%d개를 구매했습니다."),
    ENTER_LOTTO_WINNING_NUMBERS("당첨 번호를 입력해 주세요."),
    ENTER_BONUS_NUMBER("보너스 번호를 입력해 주세요.")
    ;

    private final String message;

    ViewMessages(String message) {
        this.message = message;
    }

    public String get() {
        return message;
    }
}
