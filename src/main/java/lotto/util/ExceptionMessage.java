package lotto.util;

public enum ExceptionMessage {

    INVALID_PURCHASE_AMOUNT("[ERROR] 구입 금액은 숫자여야 합니다."),
    NEGATIVE_OR_ZERO_AMOUNT("[ERROR] 구입 금액은 0보다 커야 합니다."),
    NOT_DIVISIBLE_BY_THOUSAND("[ERROR] 구입 금액은 1,000원 단위여야 합니다."),
    INVALID_WINNING_NUMBERS("[ERROR] 당첨 번호를 입력해야 합니다."),
    INVALID_WINNING_NUMBERS_SIZE("[ERROR] 로또 번호는 6개여야 합니다."),
    DUPLICATE_NUMBERS("[ERROR] 중복된 번호가 존재합니다."),
    OUT_OF_RANGE_NUMBER("[ERROR] 로또 번호는 1부터 45 사이여야 합니다."),
    BONUS_OUT_OF_RANGE("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다."),
    BONUS_DUPLICATE("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다."),
    INVALID_TICKET_COUNT("[ERROR] 구매한 로또가 없습니다.");

    private final String message;

    ExceptionMessage(String message) {
        this.message = message;
    }

    public String get() {
        return message;
    }
}
