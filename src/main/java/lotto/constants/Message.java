package lotto.constants;


public enum Message {

    REQUEST_PURCHASE_AMOUNT("구입금액을 입력해 주세요."),
    REQUEST_WINNING_NUMBERS("\n당첨 번호를 입력해 주세요."),
    REQUEST_BONUS_NUMBER("\n보너스 번호를 입력해 주세요."),

    PRINT_PURCHASE_COUNT("\n%d개를 구매했습니다.\n"),
    STATISTICS_HEADER("\n당첨 통계\n---"),
    PROFIT_RATE("총 수익률은 %.1f%%%%입니다.\n");

    private final String message;

    Message(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public String format(Object... args) {
        return String.format(message, args);
    }
}
