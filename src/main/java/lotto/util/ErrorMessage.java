package lotto.util;

public class ErrorMessage {
    public static final String INVALID_NUMBER = "[ERROR] 올바른 숫자를 입력해 주세요.";
    public static final String EMPTY_INPUT = "[ERROR] 입력값이 없습니다.";
    public static final String INVALID_AMOUNT = "[ERROR] 구입금액은 1000원 단위로 입력해 주세요.";
    public static final String EXCEED_MAX_AMOUNT = "[ERROR] 구입금액은 1억 원을 초과할 수 없습니다.";
    public static final String INVALID_LOTTO_COUNT = "[ERROR] 로또 번호는 6개여야 합니다.";
    public static final String DUPLICATE_LOTTO_NUMBER = "[ERROR] 로또 번호에 중복이 있을 수 없습니다.";
    public static final String OUT_OF_RANGE = "[ERROR] 로또 번호는 1~45 범위여야 합니다.";
    public static final String INVALID_WINNING_COUNT = "[ERROR] 당첨 번호는 정확히 6개여야 합니다.";
    public static final String DUPLICATE_WINNING_NUMBER = "[ERROR] 당첨 번호는 중복될 수 없습니다.";
    public static final String BONUS_DUPLICATE = "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.";
    public static final String BONUS_OUT_OF_RANGE = "[ERROR] 올바른 숫자 (1~45)를 입력해 주세요.";

    private ErrorMessage() {
    }
}
