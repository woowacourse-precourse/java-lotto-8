package lotto.view;

public enum OutputMessages {
    PURCHASE_MONEY_HEADER("구입금액을 입력해 주세요."),
    PURCHASE_AMOUNT("%d개를 구매했습니다."),
    WINNING_HEADER("당첨 번호를 입력해 주세요."),
    BONUS_HEADER("보너스 번호를 입력해 주세요."),
    STATISTICS_HEADER("당첨 통계\n---"),
    RANK_RESULT("%d개 일치 (%,d원) - %d개"),
    SECOND_RESULT("%d개 일치, 보너스 볼 일치 (%,d원) - %d개"),
    PROFIT_RATE("총 수익률은 %.1f%%입니다.");


    private final String outputMessage;

    OutputMessages(String outputMessage) {
        this.outputMessage = outputMessage;
    }

    public String getOutputMessage() {
        return outputMessage;
    }

    public String getFormattedOutputMessage(Object... args) {
        return String.format(outputMessage, args);
    }
}
