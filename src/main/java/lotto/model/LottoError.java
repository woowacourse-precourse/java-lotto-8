package lotto.model;

public enum LottoError {
    INVALID_PURCHASE_AMOUNT_FORMAT("[ERROR] 구입 금액은 숫자여야 합니다."),
    INVALID_PURCHASE_AMOUNT_UNIT("[ERROR] 구입 금액은 1,000원 단위여야 합니다."),
    INVALID_PURCHASE_AMOUNT_MINIMUM("[ERROR] 구입 금액은 1,000원 이상이어야 합니다."),

    INVALID_LOTTO_NUMBER_SIZE("[ERROR] 로또 번호는 6개여야 합니다."),
    INVALID_LOTTO_NUMBER_RANGE("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다."),
    INVALID_LOTTO_NUMBER_DUPLICATE("[ERROR] 로또 번호는 중복될 수 없습니다."),

    INVALID_WINNING_NUMBER_FORMAT("[ERROR] 당첨 번호는 숫자여야 합니다."),

    INVALID_BONUS_NUMBER_FORMAT("[ERROR] 보너스 번호는 숫자여야 합니다."),
    INVALID_BONUS_NUMBER_RANGE("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다."),
    INVALID_BONUS_NUMBER_DUPLICATE("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");


    private final String message;

    LottoError(String message) {
        this.message = message;
    }

    public IllegalArgumentException toException() {
        return new IllegalArgumentException(message);
    }
}
