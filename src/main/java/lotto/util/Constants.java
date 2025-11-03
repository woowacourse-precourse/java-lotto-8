package lotto.util;

public class Constants {

    public static final int LOTTO_PRICE = 1000;
    public static final int MIN_LOTTO_NUMBER = 1;
    public static final int MAX_LOTTO_NUMBER = 45;
    public static final int LOTTO_NUMBER_COUNT = 6;

    public static final String ERROR_PREFIX = "[ERROR] ";

    public static final String INPUT_PURCHASE_AMOUNT = "구입금액을 입력해 주세요.";
    public static final String INPUT_WINNING_NUMBERS = "당첨 번호를 입력해 주세요.";
    public static final String INPUT_BONUS_NUMBER = "보너스 번호를 입력해 주세요.";

    public static final String PURCHASED_LOTTOS_COUNT = "%d개를 구매했습니다.";
    public static final String WINNING_STATISTICS_HEADER = "당첨 통계\n---";
    public static final String TOTAL_RETURN_RATE = "총 수익률은 %.1f%%입니다.";

    public static final String ERROR_INVALID_PURCHASE_AMOUNT = ERROR_PREFIX + "로또 구입 금액은 1,000원 단위여야 합니다.";
    public static final String ERROR_INVALID_LOTTO_NUMBER_RANGE = ERROR_PREFIX + "로또 번호는 1부터 45 사이의 숫자여야 합니다.";
    public static final String ERROR_INVALID_LOTTO_NUMBER_COUNT = ERROR_PREFIX + "로또 번호는 6개여야 합니다.";
    public static final String ERROR_DUPLICATE_LOTTO_NUMBERS = ERROR_PREFIX + "로또 번호는 중복될 수 없습니다.";
    public static final String ERROR_DUPLICATE_BONUS_NUMBER = ERROR_PREFIX + "보너스 번호는 당첨 번호와 중복될 수 없습니다.";
    public static final String ERROR_INVALID_NUMBER_FORMAT = ERROR_PREFIX + "숫자만 입력 가능합니다.";

    private Constants() {
    }

}
