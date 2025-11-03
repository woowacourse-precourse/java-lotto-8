package lotto.common;

public enum ErrorMessage {
    INVALID_LOTTO_COUNT("로또 번호는 6개여야 합니다."),
    INVALID_LOTTO_RANGE("로또 번호는 1~45 범위의 숫자여야 합니다."),
    DUPLICATED_LOTTO_NUMBER("로또 번호는 중복될 수 없습니다."),

    INVALID_WINNING_NUMBER_COUNT("당첨 번호는 6개여야 합니다."),
    INVALID_WINNING_NUMBER_RANGE("당첨 번호는 1부터 45 사이의 숫자여야 합니다."),
    DUPLICATED_WINNING_NUMBER("당첨 번호는 중복될 수 없습니다."),

    INVALID_BONUS_NUMBER_RANGE("보너스 번호는 1부터 45 사이의 숫자여야 합니다."),
    DUPLICATED_BONUS_AND_WINNING_NUMBER("보너스 번호는 당첨 번호와 중복될 수 없습니다."),

    INVALID_PURCHASE_AMOUNT("구입 금액을 올바르게 입력해주세요."),
    INVALID_PURCHASE_AMOUNT_UNIT("구입 금액은 100원 단위여야 합니다."),
    INVALID_WINNING_NUMBER_FORMAT("당첨 번호를 올바르게 입력해주세요."),
    INVALID_BONUS_NUMBER_FORMAT("보너스 번호를 올바르게 입력해주세요."),
    ;

    private static final String PREFIX = "[ERROR] ";
    private static final String MESSAGE_FORMAT = "%s%s";

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return String.format(MESSAGE_FORMAT, PREFIX, message);
    }
}
