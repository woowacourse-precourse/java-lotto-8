package lotto.exception;

public enum WinningLottoError {
    INVALID_LOTTO_NULL("[ERROR] 로또 번호는 null일 수 없습니다."),
    INVALID_BONUS_NUMBER_NULL("[ERROR] 보너스 번호는 null일 수 없습니다."),
    DUPLICATED_LOTTO_AND_BONUS_NUMBER("[ERROR] 로또 번호와 보너스 번호는 중복되지 않아야 합니다.");

    private final String message;

    WinningLottoError(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
