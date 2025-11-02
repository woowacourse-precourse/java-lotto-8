package lotto.global;

public enum ValidateMessage {

    INVALID_NUMBER_RANGE("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다."),
    INVALID_DUPLICATE_BONUS_NUMBER("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다."),
    INVALID_DUPLICATE_NUMBER("[ERROR] 로또 번호는 중복될 수 없습니다."),
    INVALID_NUMBER_COUNT("[ERROR] 당첨 번호는 6개여야 합니다."),
    INVALID_BONUS_DIGIT("[ERROR] 보너스 번호는 숫자여야 합니다."),
    INVALID_NOT_NULL("[ERROR] 로또 번호는 null일 수 없습니다."),
    INVALID_LOTTO_COUNT("[ERROR] 로또는 최소 1개 이상이어야 합니다."),
    INVALID_LOTTO_AMOUNT_MINIMUM("[ERROR] 로또 구입 금액은 최소 0원 이상이어야 합니다."),
    INVALID_LOTTO_AMOUNT("[ERROR] 로또 구입 금액은 1,000원 단위여야 합니다."),
    INVALID_WINNING_NUMBER_FORMAT("[ERROR] 당첨 번호는 쉼표로 구분된 6개의 숫자여야 합니다."),
    INVALID_WINNING_NUMBER_EMPTY("[ERROR] 당첨 번호는 비어 있을 수 없습니다."),
    INVALID_FORMAT ("[ERROR] 올바른 숫자 형식이 아닙니다."),
    INVALID_NOT_NUMBER ("[ERROR] 입력값이 숫자가 아닙니다."),
    INVALID_EMPTY_INPUT ("[ERROR] 아무것도 입력되지 않았습니다.");

    private final String text;

    ValidateMessage(String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return text;
    }
}
