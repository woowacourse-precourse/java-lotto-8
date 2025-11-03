package lotto.util;

public enum ErrorMessage {
    LOTTO_SIZE_INVALID("로또 번호는 %d개여야 합니다."),
    LOTTO_NUMBER_OUT_OF_RANGE("로또 번호는 %d와 %d 사이여야 합니다."),
    LOTTO_NUMBER_DUPLICATE("로또 번호에 중복된 숫자가 있습니다."),

    INPUT_IS_EMPTY("입력값이 비어있습니다."),
    INPUT_NOT_A_NUMBER("입력 형식이 올바르지 않습니다."),
    INPUT_NOT_A_INT("잘못된 입력 입니다."),

    DIVISION_BY_ZERO("0으로 나눌 수 없습니다."),
    PURCHASE_AMOUNT_INVALID("구매 금액은 %d원 단위여야 합니다.");


    private static final String PREFIX = "[ERROR] ";
    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return PREFIX + message;
    }

    public String getMessage(Object... args) {
        return PREFIX + String.format(message, args);
    }
}

