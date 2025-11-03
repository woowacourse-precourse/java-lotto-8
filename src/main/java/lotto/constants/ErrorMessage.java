package lotto.constants;

public enum ErrorMessage {
    PREFIX("[ERROR] "),

    NOT_NUMBER("입력은 숫자여야 합니다."),
    PURCHASE_AMOUNT_INVALID_UNIT("구입 금액은 %d원 단위여야 합니다."),
    PURCHASE_AMOUNT_NEGATIVE("구입 금액은 0보다 커야 합니다."),

    NUMBER_OUT_OF_RANGE("%d부터 %d 사이의 숫자여야 합니다."),

    WINNING_NUMBER_INVALID_FORMAT("쉼표(,)로 구분된 %d개의 숫자여야 합니다."),
    WINNING_NUMBER_DUPLICATED("로또 번호는 중복될 수 없습니다."),

    BONUS_NUMBER_DUPLICATED("보너스 번호는 당첨 번호와 중복될 수 없습니다.");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return PREFIX.message + message;
    }

    public String format(Object... args) {
        return PREFIX.message + String.format(message, args);
    }
}