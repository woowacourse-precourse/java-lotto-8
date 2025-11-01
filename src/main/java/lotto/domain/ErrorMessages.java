package lotto.domain;

public class ErrorMessages {
    private ErrorMessages() {}
    private static final String PREFIX = "[ERROR] ";

//    Lotto
    public static final String INVALID_LOTTO_SIZE = PREFIX + "로또 번호는 6개여야 합니다.";
    public static final String DUPLICATED_NUMBER = PREFIX + "로또 번호는 중복될 수 없습니다.";
    public static final String INVALID_NUMBER_RANGE = PREFIX + "로또 번호는 1~45 사이여야 합니다.";

//    LottoGenerator
    public static final String INVALID_PURCHASE_AMOUNT_UNIT = PREFIX + "구입 금액은 1,000원 단위로 입력해야 합니다.";

}
