package lotto.exception;

public enum BonusNumberError {
    BONUS_NUMBER_RANGE_INVALID("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");

    private final String message;

    BonusNumberError(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
