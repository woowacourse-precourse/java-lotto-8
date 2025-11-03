package lotto.validation;

public enum ErrorMessage {
    ERROR_PREFIX("[ERROR] "),
    ERROR_EMPTY_INPUT("값을 입력해야 합니다."),
    ERROR_NOT_INT("값은 정수여야 합니다."),
    ERROR_LOTTO_NUMBER_OUT_OF_RANGE("로또 번호는 1부터 45 사이의 숫자여야 합니다."),
    ERROR_LOTTO_NUMBER_DUPLICATED("로또 번호는 중복될 수 없습니다."),
    ERROR_LOTTO_NUMBER_INVALID_COUNT("로또 번호는 6개여야 합니다."),
    ERROR_PURCHASE_AMOUNT_OUT_OF_RANGE("로또 구매 금액은 최소 1,000원 최대 10,000원 입니다."),
    ERROR_PURCHASE_AMOUNT_INVALID_UNIT("로또 구매 금액은 1,000 단위로 입력해야 합니다.");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return ERROR_PREFIX.message + message;
    }
}
