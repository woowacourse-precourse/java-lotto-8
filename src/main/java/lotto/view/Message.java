package lotto.view;

public enum Message {

    REQUEST_AMOUNT_MESSAGE("구입금액을 입력해 주세요."),
    REQUEST_MAIN_WINNING_NUMBERS_MESSAGE("\n당첨 번호를 입력해 주세요."),
    REQUEST_BONUS_WINNING_NUMBERS_MESSAGE("\n보너스 번호를 입력해 주세요."),


    RENDER_LOTTO_COUNT("개를 구매했습니다."),

    ;
    private final String displayText;

    Message(String displayText) {
        this.displayText = displayText;
    }

    public String getDisplayText() {
        return displayText;
    }
}
