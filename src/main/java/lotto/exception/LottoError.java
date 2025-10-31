package lotto.exception;

public enum LottoError {
    INVALID_LOTTO_NULL("[ERROR] 로또 번호는 null일 수 없습니다."),
    INVALID_LOTTO_COLLECTION_VALUE_NULL("[ERROR] 로또의 컬렉션 값이 null일 수 없습니다."),
    INVALID_PURCHASE_AMOUNT("[ERROR] 로또 구입금액은 1,000원 단위여야 합니다."),
    INVALID_LOTTO_SIZE("[ERROR] 로또 번호는 6개여야 합니다."),
    INVALID_LOTTO_RANGE("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다."),
    DUPLICATED_LOTTO_NUMBER("[ERROR] 로또 번호는 중복되지 않아야 합니다.");

    private final String message;

    LottoError(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
