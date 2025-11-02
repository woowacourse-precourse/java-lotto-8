package lotto.error;

public enum ErrorMessage {
    INVALID_MONEY_POSITIVE("구입 금액은 0보다 커야 합니다."),
    INVALID_MONEY_UNIT("구입 금액은 1,000원 단위여야 합니다."),
    INVALID_LOTTO_SIZE("로또 번호는 6개여야 합니다."),
    INVALID_LOTTO_RANGE("로또 번호는 1부터 45 사이의 숫자여야 합니다."),
    INVALID_LOTTO_DUPLICATE("로또 번호는 중복될 수 없습니다."),
    INVALID_BONUS_RANGE("보너스 번호는 1부터 45 사이의 숫자여야 합니다."),
    INVALID_BONUS_DUPLICATE("보너스 번호는 당첨 번호와 중복될 수 없습니다."),
    INVALID_INPUT_NOT_NUMBER("숫자를 입력해야 합니다.");

    private static final String PREFIX = "[ERROR] ";
    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String message() {
        return PREFIX + message;
    }
}

