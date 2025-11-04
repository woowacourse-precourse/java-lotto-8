package lotto.model;

public class ErrorMessage {
    private static final String PREFIX = "[ERROR] ";
    public static final String NUMBER_ONLY_SIX = PREFIX + "로또 번호는 6개여야 합니다.";
    public static final String NUMBER_NOT_DUPLICATE = PREFIX + "로또 번호는 중복될 수 없습니다.";
    public static final String ONE_BETWEEN_FORTY_FIVE = PREFIX + "1 ~ 45 사이 숫자만 입력 가능합니다.";
    public static final String PURCHASE_NOT_NEGATIVE_DIGIT = PREFIX + "구입금액은 음수를 입력할 수 없습니다.";
    public static final String PURCHASE_ONLY_DIGIT = PREFIX + "구입금액은 숫자만 입력할 수 있습니다.";
    public static final String PURCHASE_SEPARATE_UNIT_WON = PREFIX + "구입금액은 1,000원 단위로 나누어떨어져야합니다.";
}
