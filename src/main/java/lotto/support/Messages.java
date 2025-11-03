package lotto.support;

import static lotto.support.Constants.ERROR_PREFIX;

public final class Messages {
    private Messages() {}

    // 안내
    public static final String ASK_PURCHASE = Constants.LABEL_PURCHASE;
    public static final String ASK_WINNING  = Constants.LABEL_WINNING;
    public static final String ASK_BONUS    = Constants.LABEL_BONUS;

    // 에러
    public static final String ERR_EMPTY_INPUT = ERROR_PREFIX + "빈 입력은 허용되지 않습니다.";
    public static final String ERR_NAN_PURCHASE = ERROR_PREFIX + "구입 금액은 숫자여야 합니다.";
    public static final String ERR_NAN_BONUS    = ERROR_PREFIX + "보너스 번호는 숫자여야 합니다.";
    public static final String ERR_WIN_INPUT_EMPTY = ERROR_PREFIX + "당첨 번호 입력이 비어 있습니다.";
    public static final String ERR_WIN_SIZE = ERROR_PREFIX + "당첨 번호는 6개여야 합니다.";
    public static final String ERR_ONLY_NUMBER = ERROR_PREFIX + "숫자만 입력할 수 있습니다.";
    public static final String ERR_AMOUNT_POSITIVE = ERROR_PREFIX + "구입 금액은 1,000원 이상의 양수여야 합니다.";
    public static final String ERR_AMOUNT_UNIT = ERROR_PREFIX + "구입 금액은 1,000원 단위여야 합니다.";
    public static final String ERR_LOTTO_SIZE = ERROR_PREFIX + "로또 번호는 6개여야 합니다.";
    public static final String ERR_RANGE = ERROR_PREFIX + "로또 번호는 1부터 45 사이여야 합니다.";
    public static final String ERR_DUPLICATE = ERROR_PREFIX + "로또 번호는 중복될 수 없습니다.";
    public static final String ERR_BONUS_RANGE = ERROR_PREFIX + "보너스 번호는 1부터 45 사이여야 합니다.";
    public static final String ERR_BONUS_DUP = ERROR_PREFIX + "보너스 번호는 당첨 번호와 중복될 수 없습니다.";
}
