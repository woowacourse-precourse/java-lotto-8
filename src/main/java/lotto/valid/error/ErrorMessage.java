package lotto.valid.error;

public enum ErrorMessage {

    INVALID_AMOUNT("구입 금액은 1000원 단위의 양의 정수여야 합니다."),
    INVALID_NUMBER_COUNT("로또 번호는 6개여야 합니다."),
    INVALID_NUMBER_RANGE("로또 번호는 1부터 45 사이의 숫자여야 합니다."),
    DUPLICATE_NUMBER("로또 번호는 중복될 수 없습니다."),
    INVALID_BONUS_DUP("보너스 번호는 당첨 번호와 중복될 수 없습니다.");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String message() {
        return message;
    }

    public IllegalArgumentException exception() {
        return new IllegalArgumentException("[ERROR] " + message);
    }
}
