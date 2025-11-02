package lotto.exception;

public enum ErrorMessage {
    MONEY_LESS_THAN_STANDARD("금액은 1,000원 이상만 입력 가능합니다."),
    INVALID_NUMBER_INPUT("숫자를 입력해주세요."),
    INVALID_LOTTO_SIZE("로또 번호는 6개여야 합니다."),
    DUPLICATE_IS_NOT_ALLOWED("로또 번호는 중복될 수 없습니다."),
    NUMBER_NOT_IN_VALID_RANGE("로또 번호는 1부터 45 사이의 숫자여야 합니다."),
    ALREADY_EXIST_IN_WINNING_LOTTO("보너스 번호로는 당첨 번호와 다른 번호를 입력해주세요."),
    MONEY_NOT_DIVIDABLE("금액은 1,000원 단위로만 입력 가능합니다.");

    private final String errorMessage;

    ErrorMessage(final String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public String getErrorMessage() {
        return "[ERROR] " + errorMessage;
    }
}
