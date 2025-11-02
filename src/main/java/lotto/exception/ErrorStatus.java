package lotto.exception;

public enum ErrorStatus {
    // 공통 검증 오류
    INVALID_PURCHASE_AMOUNT("[ERROR] 구입 금액은 1,000원 단위여야 합니다."),
    NOT_A_NUMBER("[ERROR] 입력은 숫자여야 합니다."),

    // Lotto 관련 오류
    INVALID_LOTTO_SIZE("[ERROR] 로또 번호는 6개여야 합니다."),
    INVALID_LOTTO_RANGE("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다."),
    DUPLICATE_LOTTO_NUMBER("[ERROR] 로또 번호는 중복되지 않아야 합니다."),

    // 보너스 번호 관련 오류
    INVALID_BONUS_RANGE("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다."),
    DUPLICATE_BONUS_NUMBER("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다."),

    // 당첨 번호 입력 관련 오류
    INVALID_WINNING_FORMAT("[ERROR] 당첨 번호는 쉼표로 구분된 숫자여야 합니다.");

    private final String message;

    ErrorStatus(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
