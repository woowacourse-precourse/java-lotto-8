package lotto.util;

public enum ViewMessages {

    ENTER_LOTTO_PURCHASE_AMOUNT("구입금액을 입력해 주세요."),
    LOTTO_QUANTITY("%d개를 구매했습니다."),
    ENTER_LOTTO_WINNING_NUMBERS("당첨 번호를 입력해 주세요."),
    ENTER_BONUS_NUMBER("보너스 번호를 입력해 주세요."),
    WINNING_STATISTICS_HEADER("당첨 통계\n---"),
    FIFTH_FANK_MESSAGE("3개 일치 (5,000원) - %d개"),
    FOURTH_FANK_MESSAGE("4개 일치 (50,000원) - %d개"),
    THIRD_FANK_MESSAGE("5개 일치 (1,500,000원) - %d개"),
    SECOND_FANK_MESSAGE("5개 일치, 보너스 볼 일치 (30,000,000원) - %d개"),
    FIRST_FANK_MESSAGE("6개 일치 (2,000,000,000원) - %d개"),
    PROFIT_RATE_MESSAGE("총 수익률은 %.1f%%입니다.");
    ;

    private final String message;

    ViewMessages(String message) {
        this.message = message;
    }

    public String get() {
        return message;
    }
}
