package lotto.domain.lotto;

public enum LottoErrorMessage {

    INVALID_LOTTO_FORMAT("로또 번호는 6개여야 합니다."),
    INVALID_LOTTO_NUMBER_RANGE("로또 번호는 1 ~ 45 까지의 숫자여야 합니다."),
    DUPLICATE_LOTTO_NUMBER("로또 번호는 중복될수 없습니다.");

    private final String message;

    LottoErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return "[ERROR] " + message;
    }
}
