package lotto.model.exception;

public enum ErrorType {
    // 보너스 번호 에러.
    EMPTY_BONUS_NUMBER("보너스 번호를 입력해야 합니다."),
    INVALID_BONUS_NUMBER_FORMAT("보너스 번호에 숫자만 입력해야 합니다."),
    INVALID_BONUS_NUMBER_RANGE("보너스 번호는 1부터 45까지의 숫자만 입력해야 합니다."),
    DUPLICATED_BONUS_NUMBER_WITH_WINNING_NUMBER("보너스 번호는 당첨 번호와 중복될 수 없습니다."),

    // 당첨 번호 에러.
    EMPTY_WINNING_NUMBERS("당첨 번호를 입력해야 합니다."),
    INVALID_COUNT_WINNING_NUMBERS("당첨 번호는 6개여야 합니다."),
    INVALID_WINNING_NUMBERS_FORMAT("당첨 번호에는 숫자와 쉼표 외에 다른 문자를 입력할 수 없습니다."),
    INVALID_WINNING_NUMBERS_RANGE("당첨 번호는 1부터 45까지의 숫자여야 합니다."),
    DUPLICATED_WINNING_NUMBERS("당첨 번호는 중복된 숫자를 입력할 수 없습니다."),
    INVALID_WINNING_NUMBERS_START_OR_END_FORMAT("당첨 번호는 숫자로 시작하고, 숫자로 끝나게 입력해야 합니다."),

    // 로또 번호 에러.
    INVALID_COUNT_LOTTO_NUMBERS("로또 번호는 6개여야 합니다."),
    DUPLICATED_LOTTO_NUMBERS("로또 번호에 중복된 숫자가 있습니다."),
    INVALID_LOTTO_NUMBERS_RANGE("로또 번호는 1부터 45까지여야 합니다."),

    // 로또 구입 금액 에러.
    INVALID_PURCHASE_PRICE_UNIT("로또 구입 금액은 1,000원 단위로 입력해야 합니다."),
    INVALID_PURCHASE_PRICE_FORMAT("로또 구입 금액은 숫자만 입력해야 합니다."),
    EMPTY_PURCHASE_PRICE("로또 구입 금액에 아무것도 입력하지 않았습니다."),
    INVALID_PURCHASE_RANGE("로또 구입 금액이 0보다 커야 합니다.");

    private final String message;

    ErrorType(String message){
        this.message = message;
    }

    public String getMessage(){
        return "[ERROR] " + this.message + "\n";
    }
}
