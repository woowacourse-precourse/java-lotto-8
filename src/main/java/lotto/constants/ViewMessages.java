package lotto.constants;

public class ViewMessages {
    private ViewMessages() {}

    /* ===== 입력 안내 ===== */
    public static final String PROMPT_PURCHASE = "구입금액을 입력해 주세요.";
    public static final String PROMPT_WINNING  = "\n당첨 번호를 입력해 주세요.";
    public static final String PROMPT_BONUS    = "\n보너스 번호를 입력해 주세요.";

    /* ===== 에러 출력 ===== */
    public static final String ERROR_PREFIX = "[ERROR] ";

    /* ===== 결과/출력 포맷 ===== */
    public static final String PURCHASED_COUNT_FMT = "%d개를 구매했습니다.%n";
    public static final String RESULT_TITLE        = "당첨 통계";
    public static final String RESULT_DIVIDER      = "---";
    public static final String RANK_LINE_FMT       = "%s - %d개%n";
    public static final String PROFIT_FMT          = "총 수익률은 %s%%입니다.%n";
}
