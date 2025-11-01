package lotto.validation;

public enum ErrorMessage {
    DUPLICATION_LIST_ERROR("입력 값들은 서로 중복되지 않아야 합니다."),
    LENGTH_ERROR("입력 값의 개수는 %d개 여야 합니다."),
    NUMBER_IN_RANGE_ERROR("입력 값의 범위는 %d부터 %d 사이의 숫자여야 합니다."),
    STRING_TO_INTEGER_ERROR("입력 값은 숫자로만 이루어져 있어야 합니다."),
    MULTIPLE_NUMBER_ERROR("입력 값은 %d의 배수여야 합니다."),
    BONUS_NUMBER_DUPLICATED_ERROR("보너스 번호는 당첨 번호와 중복될 수 없습니다."),
    ;

    private static final String PREFIX = "[ERROR] ";

    private String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return PREFIX + String.format(message);
    }
}
