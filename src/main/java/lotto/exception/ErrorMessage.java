package lotto.exception;

public enum ErrorMessage {
    MONEY_NOT_NUMBER("[ERROR] 구입 금액은 숫자여야 합니다."),
    MONEY_BELOW_MINIMUM("[ERROR] 구입 금액은 1,000원 이상이어야 합니다."),
    MONEY_NOT_MULTIPLE_OF_UNIT("[ERROR] 구입 금액은 1,000원 단위로 입력해야 합니다."),
    INVALID_LOTTO_QUANTITY("[ERROR] 발행할 로또 수량은 1개 이상이어야 합니다."),
    WINNING_NUMBERS_NOT_NUMBER("[ERROR] 당첨 번호는 숫자여야 합니다."),
    WINNING_NUMBERS_INVALID_COUNT("[ERROR] 당첨 번호는 6개여야 합니다."),
    WINNING_NUMBERS_OUT_OF_RANGE("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다."),
    WINNING_NUMBERS_DUPLICATE("[ERROR] 당첨 번호는 중복될 수 없습니다."),
    LOTTO_INVALID_COUNT("[ERROR] 로또 번호는 6개여야 합니다."),
    LOTTO_DUPLICATE("[ERROR] 로또 번호는 중복될 수 없습니다."),
    BONUS_NUMBER_NOT_NUMBER("[ERROR] 보너스 번호는 숫자여야 합니다."),
    BONUS_NUMBER_NOT_SINGLE("[ERROR] 보너스 번호는 단일 숫자여야 합니다."),
    BONUS_NUMBER_OUT_OF_RANGE("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다."),
    BONUS_NUMBER_DUPLICATE("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String message() {
        return message;
    }
}

