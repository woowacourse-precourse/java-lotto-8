package lotto.exception;

public enum LottoError {
    LOTTO_NUMBER_NULL_INVALID("[ERROR] 로또 번호는 null일 수 없습니다."),
    LOTTO_COLLECTION_VALUE_NULL_INVALID("[ERROR] 로또의 컬렉션 값이 null일 수 없습니다."),
    PURCHASE_AMOUNT_INVALID("[ERROR] 로또 구입금액은 1,000원 단위여야 합니다."),
    LOTTO_NUMBER_SIZE_INVALID("[ERROR] 로또 번호는 6개여야 합니다."),
    LOTTO_NUMBER_RANGE_INVALID("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다."),
    LOTTO_NUMBER_DUPLICATED("[ERROR] 로또 번호는 중복되지 않아야 합니다."),
    LOTTO_NUMBER_NOT_IN_NATURAL_ORDER("[ERROR] 로또 번호는 오름차순으로 정렬되어야 합니다.");

    private final String message;

    LottoError(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
