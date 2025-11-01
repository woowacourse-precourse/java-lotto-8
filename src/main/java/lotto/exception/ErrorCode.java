package lotto.exception;

public enum ErrorCode {
    // 입력 유효성 예외
    INVALID_MONEY_POSITIVE("구입 금액은 0보다 커야 합니다."),
    INVALID_MONEY_UNIT("구입 금액은 1,000원 단위여야 합니다."),
    INVALID_LOTTO_NUMBER_COUNT("로또 번호는 6개여야 합니다."),
    INVALID_LOTTO_NUMBER_RANGE("로또 번호는 1부터 45 사이의 숫자여야 합니다."),
    INVALID_LOTTO_DUPLICATE("로또 번호는 중복될 수 없습니다.");

    private final String message;

    ErrorCode(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
