package lotto.common;

public enum Prompt {
    INPUT_BUDGET("구입금액을 입력해 주세요."),
    INPUT_WINNING_NUMBERS("당첨 번호를 입력해 주세요."),
    INPUT_BONUS_NUMBERS("보너스 번호를 입력해 주세요."),
    OUTPUT_LOTTO_PURCHASE("%d개를 구매했습니다."),
    OUTPUT_LOTTO_PROFIT_RATE("총 수익률은 %s%%입니다.");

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
