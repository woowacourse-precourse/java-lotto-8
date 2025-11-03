package lotto.message;

public enum ExceptionMessage {
    EMPTY_EXCEPTION_MESSAGE("[ERROR] 입력 값이 비어있습니다."),
    AMOUNT_NUMBER_EXCEPTION_MESSAGE("[ERROR] 구입금액은 소수점 없이 양수 1000단위로 입력해주세요."),
    WINNING_NUMBER_EXCEPTION_MESSAGE("[ERROR] 당첨 로또는 1~45 사이의 숫자를 쉼표로 구분하여 6개 나열해주세요."),
    WINNING_HAS_6_EXCEPTION_MESSAGE("[ERROR] 당첨 로또는 6개 등록해야 합니다."),
    BONUS_NUMBER_EXCEPTION_MESSAGE("[ERROR] 보너스 번호는 1 ~ 45 사이의 양수로 입력해주세요."),
    BONUS_DUP_WINNING_EXCEPTION_MESSAGE("[ERROR] 보너스 번호는 당첨 번호와 다른 번호로 입력해줏요.");

    private final String message;

    ExceptionMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
