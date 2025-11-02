package lotto.Error;

public enum Error {
    EMPTY("입력값이 비어있습니다."),
    INVALID_NUMBERS_NUMERIC("당첨 번호의 입력 형식을 확인해 주세요."),
    INVALID_AMOUNT_NUMERIC("구입금액은 숫자만 입력할 수 있습니다."),
    INVALID_AMOUNT_UNIT("구입금액은 1000원 단위로 입력할 수 있습니다."),
    OUT_OF_AMOUNT_LIMIT("로또는 최대 10만원까지 가능합니다"),
    INVALID_BALL_NUMBER("로또 번호는 1 ~ 45까지 가능합니다."),
    DUPLICATE_BALL_NUMBER("당첨 번호에 중복된 숫자가 있습니다."),
    INVALID_BONUS_NUMERIC("보너스 번호는 숫자만 입력할 수 있습니다."),
    INVALID_BONUS_BALL("보너스 번호는 당첨 번호와 중복될 수 없습니다."),
    INVALID_BALL_COUNT("로또 번호는 6개여야 합니다.");

    private final String prefix = "[ERROR] %s";
    private final String message;

    Error(String message) {
        this.message = message;
    }

    public String getMessage() {
        return String.format(prefix, message);
    }

}

