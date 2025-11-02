package lotto.view;


public enum OutputMessage {
    PURCHASE_COUNT("%d개를 구매했습니다."),
    STATISTICS_HEADER("당첨 통계\n---"),
    PROFIT_RATE("총 수익률은 %s%%입니다."),
    MATCH_COUNT_FORMAT("%d개 일치 (%s원) - %d개"),
    MATCH_WITH_BONUS("5개 일치, 보너스 볼 일치 (%s원) - %d개");

    private final String message;

    OutputMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public String format(Object... args) {
        return String.format(message, args);
    }
}
