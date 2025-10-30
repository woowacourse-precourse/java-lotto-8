package lotto.io.constant;

public enum ErrorMessage {

    UNIT_ERROR("[ERROR] 로또 단위는 1000원입니다. 1000의 배수값을 입력해주세요."),
    NUMBER_DUPLICATED_ERROR("[ERROR] 로또 번호는 중복되지 않는 6개여야 합니다."),
    SEPARATOR_ERROR("[ERROR] 쉼표 구분자를 통해 중복되지 않는 6개의 숫자를 구분해주세요."),
    RANGE_ERROR("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다."),
    NON_POSITIVE_ERROR("[ERROR] 양의 정수를 입력해주세요."),
    NUMBERS_COUNT_ERROR("[ERROR] 로또 번호는 6개여야 합니다."),
    INVALID_BONUS_NUMBER("[ERROR] 보너스 번호는 당첨 번호에서 포함되지 않은 숫자여야 합니다.");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

}
