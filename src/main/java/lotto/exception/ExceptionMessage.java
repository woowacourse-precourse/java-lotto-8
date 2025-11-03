package lotto.exception;

public enum ExceptionMessage {
    INTEGER_PARSE_ERROR("정수여야 합니다."),

    INVALID_LOTTO_NUMBERS_SIZE("로또 번호는 %d개여야 합니다."),
    DUPLICATE_LOTTO_NUMBER("로또 번호는 중복이 없어야 합니다."),
    INVALID_LOTTO_NUMBER_RANGE("로또 번호의 숫자 범위는 %d에서 %d까지여야 합니다."),

    INVALID_AMOUNT_RANGE("구입 금액은 양수여야 합니다."),
    INVALID_AMOUNT_UNIT("구입 금액은 %d원으로 나누어 떨어져야 합니다."),
    INVALID_QUANTITY_RANGE("구입 수량은 %d개 이하여야 합니다."),
    ;

    private final String message;

    ExceptionMessage(String message) {
        this.message = message;
    }

    public String message() {
        return message;
    }
}
