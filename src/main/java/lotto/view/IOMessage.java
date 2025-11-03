package lotto.view;

public enum IOMessage {
    // input message
    INPUT_PURCHASE_AMOUNT("구입금액을 입력해 주세요."),
    INPUT_WINNING_NUMBER("당첨 번호를 입력해 주세요."),
    INPUT_BONUS_NUMBER("보너스 번호를 입력해 주세요."),

    // output message
    OUTPUT_PURCHASED_LOTTO_COUNT("개를 구매했습니다."),
    OUTPUT_WINNING_STATISTIC_HEADER("당첨 통계\n---"),
    OUTPUT_WINNING_STATISTIC_FORMAT("%s (%s원) - %d개\n"),
    OUTPUT_RATE_OF_RETURN("총 수익률은 $s%%d입니다.");

    private final String message;

    IOMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
