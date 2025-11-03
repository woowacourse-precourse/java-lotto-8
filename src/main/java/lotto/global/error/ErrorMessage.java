package lotto.global.error;

public enum ErrorMessage {
    PURCHASE_AMOUNT_NOT_DIVISIBLE("[ERROR] 구입 금액은 1,000원 단위로 입력해야 합니다."),
    PURCHASE_AMOUNT_NOT_A_NUMBER("[ERROR] 구입 금액은 숫자여야 합니다."),
    PURCHASE_AMOUNT_ZERO_OR_LESS("[ERROR] 구입 금액은 0보다 커야 합니다."),

    LOTTO_NUMBER_COUNT_INVALID("[ERROR] 로또 번호는 6개여야 합니다."),
    LOTTO_NUMBER_DUPLICATED("[ERROR] 로또 번호는 중복될 수 없습니다."),
    LOTTO_NUMBER_OUT_OF_RANGE("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다."),

    WINNING_NUMBERS_NOT_A_NUMBER("[ERROR] 당첨 번호는 숫자여야 합니다."),
    WINNING_NUMBERS_INVALID_FORMAT("[ERROR] 당첨 번호는 쉼표(,)로 구분된 6개의 숫자여야 합니다."),

    BONUS_NUMBER_NOT_A_NUMBER("[ERROR] 보너스 번호는 숫자여야 합니다."),
    BONUS_NUMBER_OUT_OF_RANGE("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다."),
    BONUS_NUMBER_DUPLICATED_WITH_WINNING_NUMBERS("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}