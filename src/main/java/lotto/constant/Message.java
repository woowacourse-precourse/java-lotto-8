package lotto.constant;

public class Message {
    private Message() {}

    private static final String ERROR_PREFIX = "[ERROR] ";

    public static final String ERROR_INVALID_NUMBER = ERROR_PREFIX + "숫자를 입력해야 합니다.";

    public static final String ERROR_INVALID_PURCHASE_AMOUNT_POSITIVE =
            ERROR_PREFIX + "구입 금액은 양수여야 합니다.";
    public static final String ERROR_INVALID_PURCHASE_AMOUNT_UNIT =
            ERROR_PREFIX + "구입 금액은 1,000원 단위여야 합니다.";

    public static final String ERROR_INVALID_LOTTO_SIZE =
            ERROR_PREFIX + "로또 번호는 6개여야 합니다.";
    public static final String ERROR_INVALID_LOTTO_RANGE =
            ERROR_PREFIX + "로또 번호는 1부터 45 사이의 숫자여야 합니다.";
    public static final String ERROR_DUPLICATE_LOTTO_NUMBER =
            ERROR_PREFIX + "로또 번호에 중복된 숫자가 있습니다.";

    public static final String ERROR_INVALID_BONUS_RANGE =
            ERROR_PREFIX + "보너스 번호는 1부터 45 사이의 숫자여야 합니다.";
    public static final String ERROR_DUPLICATE_BONUS_NUMBER =
            ERROR_PREFIX + "보너스 번호는 당첨 번호와 중복될 수 없습니다.";

    public static final String INPUT_PURCHASE_AMOUNT = "구입금액을 입력해 주세요.";
    public static final String INPUT_WINNING_NUMBERS = "\n당첨 번호를 입력해 주세요.";
    public static final String INPUT_BONUS_NUMBER = "\n보너스 번호를 입력해 주세요.";

    public static final String OUTPUT_PURCHASE_COUNT = "개를 구매했습니다.";
    public static final String OUTPUT_STATISTICS_HEADER = "당첨 통계";
    public static final String OUTPUT_STATISTICS_DIVIDER = "---";
    public static final String OUTPUT_PROFIT_RATE = "총 수익률은 %.1f%%입니다.";
    public static final String OUTPUT_MATCH_COUNT = "개 일치";
    public static final String OUTPUT_BONUS_MATCH = ", 보너스 볼 일치";
}
