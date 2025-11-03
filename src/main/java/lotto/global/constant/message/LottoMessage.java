package lotto.global.constant.message;

public enum LottoMessage {
    INPUT_MONEY_AMOUNT("구입금액을 입력해 주세요."),
    LOTTO_COUNT_FORMAT("\n%d개를 구매했습니다.\n"),
    INPUT_WINNER_NUMBERS("\n당첨 번호를 입력해 주세요."),
    INPUT_BONUS_NUMBER("\n보너스 번호를 입력해 주세요."),
    RESULT_HEADER("\n당첨 통계\n---"),
    PROFIT_RATE_FORMAT("총 수익률은 %.1f%%입니다.");

    private final String text;

    LottoMessage(String text)  {
        this.text = text;
    }

    public String getText() {
        return text;
    }
}
