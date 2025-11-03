package lotto.util;

public enum ErrorMessage {

    // 공통 입력 오류
    EMPTY_INPUT("입력값이 비어있습니다. 값을 입력해주세요."),
    NOT_NUMBER("숫자만 입력 가능합니다."),

    // 로또 생성 관련
    INVALID_LOTTO_NUMBER_COUNT("로또 번호는 6개여야 합니다."),
    INVALID_LOTTO_NUMBER_OUT_OF_RANGE("로또 번호는 1부터 45 사이의 숫자여야 합니다."),
    DUPLICATE_LOTTO_NUMBER("로또 번호에 중복된 숫자가 존재합니다."),

    // 구입 금액 관련
    LOTTO_TICKETS_EMPTY("로또는 1장 이상 구매해야 합니다."),
    INVALID_PURCHASE_UNIT("구입 금액은 1,000원 단위여야 합니다."),
    INVALID_PURCHASE_MINIMUM("구입 금액은 1,000원 이상이어야 합니다."),
    INVALID_ZERO_AMOUNT("구입 금액은 0보다 커야 합니다."),

    // 당첨 번호 관련
    INVALID_WINNING_NUMBER_COUNT("당첨 번호는 쉼표(,)로 구분된 6개의 숫자여야 합니다."),
    INVALID_WINNING_NUMBER_OUT_OF_RANGE("당첨 번호는 1부터 45 사이의 숫자여야 합니다."),
    DUPLICATE_WINNING_NUMBER("당첨 번호에 중복된 숫자가 존재합니다."),

    // 보너스 번호 관련
    INVALID_BONUS_NUMBER_COUNT("보너스 번호는 1개의 숫자만 입력해야 합니다."),
    INVALID_BONUS_NUMBER_OUT_OF_RANGE("보너스 번호는 1부터 45 사이의 숫자여야 합니다."),
    DUPLICATE_BONUS_NUMBER("보너스 번호는 당첨 번호와 중복될 수 없습니다.");

    private static final String ERROR_PREFIX = "[ERROR] ";
    private final String message;

    ErrorMessage(String message) {
        this.message = ERROR_PREFIX + message;
    }

    public String getMessage() {
        return message;
    }
}
