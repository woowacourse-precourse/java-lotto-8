package lotto.common.constants;

public final class ViewMessage {

    // InputView
    public static final String MESSAGE_INPUT_PURCHASE_AMOUNT = "구입금액을 입력해 주세요.";
    public static final String MESSAGE_INPUT_WINNING_NUMBERS = "당첨 번호를 입력해 주세요.";
    public static final String MESSAGE_INPUT_BONUS_NUMBER = "보너스 번호를 입력해 주세요.";

    // OutputView
    public static final String MESSAGE_OUTPUT_PURCHASED_COUNT = "%d개를 구매했습니다.";
    public static final String MESSAGE_OUTPUT_STATISTICS_HEADER = "당첨 통계";
    public static final String MESSAGE_OUTPUT_STATISTICS_SEPARATOR = "---";
    public static final String MESSAGE_OUTPUT_STATISTICS_3 = "3개 일치 (5,000원) - %d개";
    public static final String MESSAGE_OUTPUT_STATISTICS_4 = "4개 일치 (50,000원) - %d개";
    public static final String MESSAGE_OUTPUT_STATISTICS_5 = "5개 일치 (1,500,000원) - %d개";
    public static final String MESSAGE_OUTPUT_STATISTICS_5_BONUS = "5개 일치, 보너스 볼 일치 (30,000,000원) - %d개";
    public static final String MESSAGE_OUTPUT_STATISTICS_6 = "6개 일치 (2,000,000,000원) - %d개";
    public static final String MESSAGE_OUTPUT_PROFIT = "총 수익률은 %s입니다.";

    private ViewMessage() {
    }
}
