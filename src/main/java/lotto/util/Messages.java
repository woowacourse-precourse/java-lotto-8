package lotto.util;

public final class Messages {
    // 상수
    public static final String PROMPT_AMOUNT = "구입금액을 입력해 주세요.";
    public static final String PROMPT_WINNING = "당첨 번호를 입력해 주세요.";
    public static final String PROMPT_BONUS = "보너스 번호를 입력해 주세요.";

    public static final String TITLE_STAT = "당첨 통계";
    public static final String TITLE_SEPARATOR = "---";

    public static final String MSG_PURCHASED_COUNT_SUFFIX = "개를 구매했습니다.";
    public static final String MSG_TOTAL_PROFIT_PREFIX = "총 수익률은 ";
    public static final String MSG_TOTAL_PROFIT_SUFFIX = "입니다.";

    public static final String ERR_PREFIX = "[ERROR] ";
    public static final String ERR_AMOUNT_NUMBER = ERR_PREFIX + "구입 금액은 숫자여야 합니다.";
    public static final String ERR_AMOUNT_POSITIVE = ERR_PREFIX + "구입 금액은 1,000원 이상이어야 합니다.";
    public static final String ERR_AMOUNT_UNIT = ERR_PREFIX + "구입 금액은 1,000원 단위로 입력해야 합니다.";
    public static final String ERR_TOKEN_EMPTY = ERR_PREFIX + "빈 값이 포함되어 있습니다.";
    public static final String ERR_NUMBER_FORMAT = ERR_PREFIX + "숫자 형식이 올바르지 않습니다.";
    public static final String ERR_WINNING_COUNT = ERR_PREFIX + "당첨 번호는 쉼표로 구분된 6개여야 합니다.";

    private Messages() {}
}
