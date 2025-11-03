package lotto.exception;

public class ErrorMessage {

    private static final String PREFIX = "[ERROR] ";

    // Lotto 관련 예외
    public static final String INVALID_LOTTO_SIZE = PREFIX + "로또 번호는 6개여야 합니다.";
    public static final String INVALID_LOTTO_NUMBER_RANGE = PREFIX + "로또 번호는 1부터 45사이의 숫자여야 합니다.";
    public static final String DUPLICATED_LOTTO_NUMBER = PREFIX + "로또 번호는 중복될 수 없습니다.";

    // 구입 금액 관련 예외
    public static final String INVALID_PURCHASE_AMOUNT = PREFIX + "구입 금액은 1000원 단위여야 합니다.";
    public static final String INVALID_NUMBER_FORMAT = PREFIX + "숫자를 입력해야합니다.";

    // 로또 당첨 번호 관련 예외
    public static final String INVALID_WINNING_NUMBER_SIZE = PREFIX + "당첨 번호는 6개여야 합니다.";
    public static final String INVALID_WINNING_NUMBER_FORMAT = PREFIX + "당첨 번호는 쉼표로 구분된 숫자여야 합니다.";

    // 보너스 번호 관련 예외
    public static final String DUPLICATED_BONUS_NUMBER = PREFIX + "보너스 번호는 당첨 번호와 중복될 수 없습니다.";

    private ErrorMessage() {
        throw new AssertionError("유틸리티 클래스는 인스턴스화할 수 없습니다.");
    }
}
