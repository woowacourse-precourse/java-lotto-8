package lotto.exception;

public class LottoException {

    public final static String MONEY_FORMAT = "[ERROR] 구입 금액은 1000원 단위이어야 합니다.";
    public final static String MONEY_NEGATIVE_NOT_ALLOWED = "[ERROR] 구입 금액은 1000원 단위이어야 합니다.";
    public final static String MONEY_NUMBER_FORMAT = "[ERROR] 구입 금액은 1000원 단위이어야 합니다.";

    public final static String LOTTO_NUMBER_INPUT_FORMAT = "[ERROR] 로또 번호는 0으로 시작할 수 없습니다.";
    public final static String LOTTO_NUMBER_SIZE = "[ERROR] 로또 번호는 6개여야 합니다.";
    public final static String LOTTO_NUMBER_RANGE = "[ERROR] 로또 번호는 1 ~ 45 사이의 숫자이어야 합니다.";
    public final static String LOTTO_NUMBER_DUPLICATE = "[ERROR] 로또 번호는 중복 되어서 안됩니다.";
    public final static String LOTTO_NUMBER_INPUT = "[ERROR] 당첨 번호는 숫자와 구분자(,)만을 포함하고, 숫자로 끝나야 합니다.";

    public final static String BONUS_NUMBER_DUPLICATE = "[ERROR] 보너스 번호는 로또 당첨 번호와 중복되어서는 안됩니다.";
    public final static String BONUS_NUMBER_RANGE = "[ERROR] 보너스 번호는 1 ~ 45 사이의 숫자이어야 합니다.";
    public final static String BONUS_NUMBER_INPUT = "[ERROR] 보너스 번호는 숫자로 입력되어야 합니다.";
    public final static String BONUS_NUMBER_FORMAT = "[ERROR] 보너스 번호는 0으로 시작할 수 없습니다.";


}
