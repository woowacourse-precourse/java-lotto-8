package lotto;

public enum ConsoleMessage {

    //도메인 관련X Message
    PURCHASE_PRICE("구입급액을 입력해 주세요."),
    PURCHASE_COUNT("개를 구매했습니다."),
    LOTTO_INPUT("당첨 번호를 입력해 주세요."),
    BONUS_INPUT("보너스 번호를 입력해 주세요."),
    WINNING_STATISTICS("당첨 통계"),
    LINE("---")
    ;


    ConsoleMessage(String message) {
        this.message = message;
    }

    private final String message;

    public String getMessage() {
        return message;
    }
}
