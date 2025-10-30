package lotto.io.constant;

public enum OutputMessage {

    PURCHASE_AMOUNT("\n%d개를 구매했습니다."),
    REWARD_COUNT("%s - %d개"),
    START_STATISTICS("\n당첨 통계\n---"),
    PROFIT_RATE("총 수익률은 %.1f%%입니다.");

    private final String template;

    OutputMessage(String template) {
        this.template = template;
    }

    public String format(Object... args) {
        return String.format(template, args);
    }

}
