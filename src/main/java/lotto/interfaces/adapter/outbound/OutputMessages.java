package lotto.interfaces.adapter.outbound;

public enum OutputMessages {
    PURCHASE_MONEY_PROMPT("구입금액을 입력해 주세요.%n"),

    PURCHASE_LOTTO_TICKETS_HEADER("%n%d개를 구매했습니다.%n"),
    PURCHASE_LOTTO_TICKETS_BODY("%s%n"),

    WINNING_NUMBER_PROMPT("%n당첨 번호를 입력해 주세요.%n"),
    BONUS_NUMBER_PROMPT("%n보너스 번호를 입력해 주세요.%n"),

    WINNING_RESULT_HEADER("%n당첨 통계%n---%n"),
    WINNING_RESULT_STATISTICS_BODY("%s - %d개%n"),
    WINNING_RESULT_PROFIT_BODY("총 수익률은 %s%%입니다.");
    private final String message;

    OutputMessages(String message) {
        this.message = message;
    }

    public String formatObject(Object... obj) {
        return this.message.formatted(obj);
    }
}
