package lotto.exception;

public class ExceptionMessage {
    public static final String PURCHASE_AMOUNT_REQUIRED = "구입 금액은 비어있거나 null 일 수 없습니다";
    public static final String PURCHASE_AMOUNT_IS_NOT_INTEGER = "구입 금액은 정수형이여야 합니다";
    public static final String PURCHASE_AMOUNT_UNIT_IS_NOT_THOUSANDS = "구입 금액은 1000원 단위여야 합니다";

    public static final String WINNING_LOTTO_REQUIRED = "당첨 번호는 비어있거나 null 일 수 없습니다";
    public static final String WINNING_LOTTO_CONTAINS_WHITE_SPACE= "당첨 번호에는 공백이 있으면 안됩니다";
    public static final String WINNING_LOTTO_SIZE_IS_NOT_VALID = "당첨 번호는 6개여야 합니다";
    public static final String WINNING_LOTTO_NUMBER_IS_NOT_VALID = "당첨 번호의 숫자는 정수형이거나, 당첨 번호에 문자가 포함되면 안됩니다";
    public static final String WINNING_LOTTO_NUMBER_RANGE_EXCEEDED = "당첨 번호의 숫자는 1~45 사이여야 합니다";
    public static final String WINNING_LOTTO_NUMBER_IS_DUPLICATED = "당첨 번호에 중복된 숫자가 존재합니다";

    public static final String BONUS_NUMBER_REQUIRED = "보너스 번호는 비어있거나 null 일 수 없습니다";
    public static final String BONUS_NUMBER_CONTAINS_WHITE_SPACE= "보너스 번호에는 공백이 있으면 안됩니다";
    public static final String BONUS_NUMBER_IS_NOT_VALID = "보너스 번호는 정수형이여야 합니다";
    public static final String BONUS_NUMBER_RANGE_EXCEEDED = "보너스 번호의 숫자는 1~45 사이여야 합니다";

    public static final String WINNING_NUMBERS_IS_DUPLICATED = "보너스 번호는 당첨 번호들과 중복되지 않아야 합니다";

    public static final String LOTTO_NUMBER_IS_DUPLICATED = "로또 번호는 중복되면 안됩니다";
}
