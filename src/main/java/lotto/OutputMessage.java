package lotto;

public enum OutputMessage {
    REQUEST_PURCHASE_AMOUNT("구입금액을 입력해 주세요."),
    REQUEST_WINNING_NUMBERS("\n당첨 번호를 입력해 주세요."),
    REQUEST_BONUS_NUMBER("\n보너스 번호를 입력해 주세요."),

    PURCHASE_COUNT_FORMAT("\n%d개를 구매했습니다.\n"),
    LOTTO_NUMBERS_FORMAT("[%s]"),
    STATISTICS_HEADER("\n당첨 통계\n---"),
    STATISTICS_RESULT_FORMAT("%s (%s원) - %d개\n"),
    PROFIT_RATE_FORMAT("총 수익률은 %.1f%%입니다.\n");

    private final String message;

    OutputMessage(String message) {
        this.message = message;
    }

    String getMessage() {
        return message;
    }
}
