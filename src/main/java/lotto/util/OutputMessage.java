package lotto.util;

public final class OutputMessage {
    public static final String PURCHASE_PROMPT = "구입금액을 입력해 주세요.";
    public static final String WINNING_NUMBER_PROMPT = "당첨 번호를 입력해 주세요.";
    public static final String BONUS_NUMBER_PROMPT = "보너스 번호를 입력해 주세요.";
    public static final String STATISTICS_HEADER = "당첨 통계";
    public static final String STATISTICS_DIVIDER = "---";
    public static final String PROFIT_FORMAT = "총 수익률은 %.1f%%입니다."; // %.1f : 소수점 둘째자리 반올림
    public static final String PURCHASE_COUNT_FORMAT = "%d개를 구매했습니다.";
    public static final String RANK_RESULT_FORMAT = "%s - %d개";

    private OutputMessage() {
    }
}