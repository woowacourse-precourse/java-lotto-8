package lotto.exception;

public enum WinningLottoError {
    LOTTO_NULL_INVALID("[ERROR] 로또 번호는 null일 수 없습니다."),
    BONUS_NUMBER_NULL_INVALID("[ERROR] 보너스 번호는 null일 수 없습니다."),
    LOTTO_AND_BONUS_NUMBER_DUPLICATED("[ERROR] 로또 번호와 보너스 번호는 중복되지 않아야 합니다.");

    private final String message;

    WinningLottoError(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
