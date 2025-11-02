package lotto.io.constant;

public enum InputMessage {

    REQUEST_PAYMENT_AMOUNT("구입금액을 입력해 주세요."),
    REQUEST_LOTTO_NUMBERS("\n당첨 번호를 입력해 주세요."),
    REQUEST_BONUS_NUMBER("\n보너스 번호를 입력해 주세요.");

    private final String message;

    InputMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

}
