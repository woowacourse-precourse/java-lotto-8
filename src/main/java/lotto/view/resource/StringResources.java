package lotto.view.resource;


public enum StringResources {

    INPUT_VIEW_QUESTION_PURCHASE_PRICE("구입금액을 입력해 주세요."),
    INPUT_VIEW_QUESTION_WINNING_NUMBER("당첨 번호를 입력해 주세요."),
    INPUT_VIEW_QUESTION_BONUS_NUMBER("보너스 번호를 입력해 주세요."),
    INPUT_VIEW_NUMBER_SPLIT_SYMBOL(","),
    OUTPUT_VIEW_PURCHASE_AMOUNT("개를 구매했습니다."),
    OUTPUT_VIEW_FINAL_TITLE("\n당첨 통계\n---"),
    OUTPUT_VIEW_FINAL_RANK_FORMAT("%s - %d개%n"),
    OUTPUT_VIEW_FINAL_PROFIT_RATE_FORMAT("총 수익률은 %.1f%%입니다.%n");

    private final String message;

    StringResources(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
