package lotto.exception;

public enum LottoTicketError {
    INVALID_LOTTO_AND_BONUS_NUMBER_NULL("[ERROR] 로또 번호와 보너스 번호는 null일 수 없습니다."),
    DUPLICATED_LOTTO_AND_BONUS_NUMBER("[ERROR] 보너스 번호는 로또 번호와 중복되지 않아야 합니다.");

    private final String message;

    LottoTicketError(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
