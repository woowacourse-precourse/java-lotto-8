package lotto.constant;

public final class LottoMessages {
    private static final String ERROR_TAG = "[ERROR]";
    private static final String SPACE = " ";

    private static final String MONEY_ERROR = "구입 금액은 %d원 단위로 입력해야 합니다.";
    private static final String LOTTO_NUMBER_RANGE_ERROR = "로또 번호는 %d부터 %d 사이의 숫자여야 합니다.";
    private static final String LOTTO_NUMBER_COUNT_ERROR = "로또 번호는 중복이 되지 않는 %d개 숫자여야 합니다.";
    private static final String BONUS_NUMBER_DUPLICATE_ERROR = "보너스 번호는 당첨 번호와 중복될 수 없습니다.";
    private static final String INVALID_VALUE_ERROR = "%d는 유효하지 않은 값입니다.";

    public static final String INPUT_MONEY_MESSAGE = "구입금액을 입력해 주세요.";
    public static final String INPUT_WINNING_NUMBER_MESSAGE = "당첨 번호를 입력해 주세요.";
    public static final String INPUT_BONUS_NUMBER_MESSAGE = "보너스 번호를 입력해 주세요.";

    public static final String BUY_LOTTO_MESSAGE = "%d개를 구매했습니다.\n";
    public static final String WINNING_RESULT_MESSAGE = "당첨 통계";
    public static final String SEPARATE_BAR = "---";
    public static final String RESULT_MESSAGE = "%d개 일치%s(%,d원) - %d개\n";
    public static final String TOTAL_PROFIT_MESSAGE = "총 수익률은 %.1f%%입니다.";
    public static final String BONUS_MESSAGE = ", 보너스 볼 일치 ";
    public static final String BLANK = " ";

    public static String moneyError(int money) {
        return ERROR_TAG + SPACE + MONEY_ERROR.formatted(money);
    }

    public static String lottoNumberRangeError(int min, int max) {
        return ERROR_TAG + SPACE + LOTTO_NUMBER_RANGE_ERROR.formatted(min, max);
    }

    public static String lottoNumberCountError(int size) {
        return ERROR_TAG + SPACE + LOTTO_NUMBER_COUNT_ERROR.formatted(size);
    }

    public static String duplicateBonusNumberError() {
        return ERROR_TAG + SPACE + BONUS_NUMBER_DUPLICATE_ERROR;
    }

    public static String invalidValueError(int rankCount) {
        return ERROR_TAG + SPACE + INVALID_VALUE_ERROR.formatted(rankCount);
    }
}
