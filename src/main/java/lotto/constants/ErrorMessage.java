// constants/ErrorMessage.java
package lotto.constants;

public class ErrorMessage {
    public static final String INVALID_LOTTO_COUNT = "[ERROR] 로또 번호는 6개여야 합니다.";
    public static final String DUPLICATE_LOTTO_NUMBERS = "[ERROR] 로또 번호는 중복될 수 없습니다.";
    public static final String INVALID_LOTTO_RANGE = "[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.";

    public static final String INVALID_MINIMUM_AMOUNT = "[ERROR] 최소 천원 이상의 금액이 필요합니다.";
    public static final String INVALID_MONEY_UNIT = "[ERROR] 구입 금액은 천원 단위여야 합니다.";

    public static final String INVALID_BONUS_RANGE = "[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.";
    public static final String DUPLICATE_BONUS_NUMBER = "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.";

    public static final String INVALID_INPUT_NULL = "[ERROR] 입력은 null이 될 수 없습니다.";
    public static final String INVALID_INPUT_EMPTY = "[ERROR] 입력은 빈 문자열이 될 수 없습니다.";
    public static final String INVALID_INPUT_NUMBER = "[ERROR] 숫자를 입력해야 합니다.";
    public static final String INVALID_POSITIVE_NUMBER = "[ERROR] 양수를 입력해야 합니다.";
    public static final String INVALID_NUMBER_RANGE = "[ERROR] 입력 범위를 초과했습니다.";


    public static final String INVALID_LOTTO_TICKET = "[ERROR] 로또를 1개 이상 구매해야 합니다.";

    private ErrorMessage() {
    }
}