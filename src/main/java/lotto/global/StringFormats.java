package lotto.global;

public class StringFormats {

    public static final String QUERY_FOR_PURCHASE_AMOUNT = "구입금액을 입력해 주세요.";
    public static final String QUERY_FOR_PRIZE_NUMBERS = "당첨 번호를 입력해 주세요.";
    public static final String QUERY_FOR_BONUS_NUMBER = "보너스 번호를 입력해 주세요.";

    public static final String MESSAGE_LOTTO_STATISTICS = "당첨 통계%n---%n";

    public static final String ERROR_INPUT_NULL_OR_BLANK = "[ERROR] 값이 입력되지 않았습니다.";
    public static final String ERROR_NOT_CONVERTIBLE_TO_INTEGER = "[ERROR] 숫자를 입력해야 합니다.";
    public static final String ERROR_WRONG_PURCHASE_AMOUNT = "[ERROR] 구입 금액은 1000원 이상이어야 합니다.";
    public static final String ERROR_NOT_DIVISIBLE_PURCHASE_AMOUNT = "[ERROR] 구입 금액은 1000원 단위로 입력해야 합니다.";
    public static final String ERROR_WRONG_LOTTO_NUMBERS_COUNT = "[ERROR] 로또 번호는 6개여야 합니다.";
    public static final String ERROR_NOT_DISTINCT_LOTTO_NUMBERS = "[ERROR] 로또 번호는 중복될 수 없습니다.";
    public static final String ERROR_WRONG_BONUS_NUMBER = "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.";
    public static final String ERROR_WRONG_PRIZE_NUMBERS_COUNT = "[ERROR] 로또 번호는 6개여야 합니다.";
    public static final String ERROR_WRONG_LOTTO_NUMBER_RANGE = "[ERROR] 로또 번호는 1에서 45 사이여야 합니다.";

    public static final String FORMAT_LOTTO_COUNT = "%d개를 구매했습니다.%n";
    public static final String FORMAT_FIFTH_PRIZE = "3개 일치 (5,000원) - %d개%n";
    public static final String FORMAT_FOURTH_PRIZE = "4개 일치 (50,000원) - %d개%n";
    public static final String FORMAT_THIRD_PRIZE = "5개 일치 (1,500,000원) - %d개%n";
    public static final String FORMAT_SECOND_PRIZE = "5개 일치, 보너스 볼 일치 (30,000,000원) - %d개%n";
    public static final String FORMAT_FIRST_PRIZE = "6개 일치 (2,000,000,000원) - %d개%n";
    public static final String FORMAT_TOTAL_PROFIT_RATE = "총 수익률은 %,.1f%%입니다.";
}
