package lotto.exception;

public class ErrorMessageConstants {

    public static final String ERROR_MESSAGE_PREFIX = "[ERROR] ";

    public static final String NOT_INTEGER = ERROR_MESSAGE_PREFIX + "정수 값만 입력해 주세요.";

    public static final String INVALID_LOTTO_PRICE_RANGE = ERROR_MESSAGE_PREFIX + "구입 금액은 1,000 ~ 50,000 이어야 합니다.";
    public static final String INVALID_LOTTO_PRICE_UNIT = ERROR_MESSAGE_PREFIX + "구입 금액은 1,000원 단위로만 입력 가능합니다.";

    public static final String INVALID_LOTTO_SIZE = ERROR_MESSAGE_PREFIX + "로또 번호는 6개여야 합니다.";
    public static final String INVALID_LOTTO_RANGE = ERROR_MESSAGE_PREFIX + "로또 번호는 1~45 사이여야 합니다.";
    public static final String INVALID_LOTTO_UNIQUE = ERROR_MESSAGE_PREFIX + "로또 번호에 중복이 없어야 합니다.";

    public static final String INVALID_WINNING_NUMBERS =
            ERROR_MESSAGE_PREFIX + "당첨 번호 입력 형식을 다시 확인해 주세요. 1~45의 정수와 ',' 구분자 || ex) 1,2,3,4,5,6";

    public static final String BONUS_NUMBER_ALREADY_SELECTED = ERROR_MESSAGE_PREFIX + "보너스 문자가 이미 당첨번호에 포함되어 있습니다.";
}
