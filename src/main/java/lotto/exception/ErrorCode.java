package lotto.exception;

public enum ErrorCode {

    INVALID_LOTTO_NUMBER_COUNT("로또 번호는 6개여야 합니다."),
    LOTTO_NUMBER_NOT_IN_RANGE("로또 번호는 1부터 45 사이의 숫자여야 합니다."),
    DUPLICATED_LOTTO_NUMBERS("로또 번호에 중복이 발생했습니다."),
    INVALID_LOTTO_PURCHASE_AMOUNT("잘못된 구입금액입니다. 1,000 단위의 금액로만 구매 가능하며, 최소 1,000원 ~ 최대 100,000 금액만 가능합니다."),
    INVALID_BONUS_NUMBER("잘못된 보너스 번호입니다. 당첨 번호와 중복되지 않는, 1~45 사이의 정수를 입력하세요."),
    DUPLICATED_BONUS_NUMBER("보너스 번호와 당첨 번호가 중복됩니다. 당첨 번호와 중복되지 않는, 1~45 사이의 정수를 입력하세요."),
    INVALID_NUMBER_FORMAT("숫자가 아닌 문자열입니다."),
    NO_ELEMENT_LOTTOS("로또가 존재하지 않습니다.");

    private final String message;

    ErrorCode(String message) {
        this.message = message;
    }

    public String getMessage() {
        return "[ERROR] " + this.message;
    }
}
