package lotto.enums;

public enum InfoMessages {
    REQUEST_PURCHASE_AMOUNT("구입금액을 입력해 주세요."),
    SHOW_PURCHASE_QUANTITY("\n%d개를 구매했습니다."),
    REQUEST_WINNING_NUMBERS("당첨 번호를 입력해 주세요."),
    REQUEST_BONUS_NUMBER("\n보너스 번호를 입력해 주세요."),
    SHOW_WINNING_STATISTICS_TITLE("\n당첨 통계\n---"),
    SHOW_WINNING_STATISTICS("%d개 일치 (%,d원) - %d개"),
    SHOW_WINNING_STATISTICS_WITH_BONUS("%d개 일치, 보너스 볼 일치 (%,d원) - %d개"),
    SHOW_RATE_OF_RETURN("총 수익률은 %.1f%%입니다.");

    private final String message;

    InfoMessages(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public String format(Object... values) {
        return String.format(this.message, values);
    }
}
