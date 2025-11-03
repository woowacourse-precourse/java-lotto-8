package lotto;

public class Config {
    public static final int LOTTO_PRICE = 1000;
    public static final int LOTTO_MIN_NUMBER = 1;
    public static final int LOTTO_MAX_NUMBER = 45;
    public static final int LOTTO_SIZE = 6;
    public static final int MIN_PURCHASE_AMOUNT = LOTTO_PRICE;

    public static final String NUMBER_DELIMITER = ",";

    public static final String ERROR_PREFIX = "[ERROR] ";
    public static final String ERROR_NOT_A_NUMBER = ERROR_PREFIX + "입력값이 숫자가 아닙니다.";
    public static final String ERROR_INVALID_AMOUNT_UNIT = ERROR_PREFIX + "구입 금액은 " + LOTTO_PRICE + "원 단위여야 합니다.";
    public static final String ERROR_AMOUNT_TOO_LOW = ERROR_PREFIX + "구입 금액은 " + MIN_PURCHASE_AMOUNT + "원 이상이어야 합니다.";
    public static final String ERROR_INVALID_NUMBER_COUNT = ERROR_PREFIX + "로또 번호는 " + LOTTO_SIZE + "개여야 합니다.";
    public static final String ERROR_DUPLICATE_NUMBERS = ERROR_PREFIX + "로또 번호에 중복된 숫자가 있습니다.";
    public static final String ERROR_INVALID_NUMBER_RANGE = ERROR_PREFIX + "로또 번호는 " + LOTTO_MIN_NUMBER + "부터 " + LOTTO_MAX_NUMBER + " 사이의 숫자여야 합니다.";
    public static final String ERROR_BONUS_DUPLICATE = ERROR_PREFIX + "보너스 번호는 당첨 번호와 중복될 수 없습니다.";
}