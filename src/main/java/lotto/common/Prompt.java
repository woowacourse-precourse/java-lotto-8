package lotto.common;

public enum Prompt {
    INPUT_BUDGET("구입금액을 입력해 주세요."),
    INPUT_WINNING_NUMBERS("당첨 번호를 입력해 주세요."),
    INPUT_BONUS_NUMBERS("보너스 번호를 입력해 주세요."),
    OUTPUT_LOTTO_PURCHASE("%d개를 구매했습니다."),
    OUTPUT_LOTTO_PROFIT_RATE("총 수익률은 %s%%입니다."),
    OUTPUT_LOTTO_STATISTICS("당첨 통계\n---"),
    OUTPUT_LOTTO_STATISTICS_FIRST("6개 일치 (2,000,000,000원) - %d개"),
    OUTPUT_LOTTO_STATISTICS_SECOND("5개 일치, 보너스 볼 일치 (30,000,000원) - %d개"),
    OUTPUT_LOTTO_STATISTICS_THIRD("5개 일치 (1,500,000원) - %d개"),
    OUTPUT_LOTTO_STATISTICS_FOURTH("4개 일치 (50,000원) - %d개"),
    OUTPUT_LOTTO_STATISTICS_FIFTH("3개 일치 (5,000원) - %d개");

    private final String message;

    Prompt(String prompt) {
        this.message = prompt;
    }

    public String getMessage() {
        return message;
    }

    public static String getLottoPurchaseMessage(int lottoCount){
        return OUTPUT_LOTTO_PURCHASE.getMessage().formatted(lottoCount);
    }

    public static String getLottoProfitRateMessage(double profitRate){
        return OUTPUT_LOTTO_PROFIT_RATE.getMessage().formatted(profitRate);
    }
}
