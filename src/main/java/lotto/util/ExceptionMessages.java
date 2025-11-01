package lotto.util;

public enum ExceptionMessages {

    NULL_INPUT("[ERROR] null이 입력되었습니다."),
    BLANK_INPUT("[ERROR] 빈 문자열이 입력되었습니다."),
    NON_NUMERIC_INPUT("[ERROR] 숫자 형식이 아닌 문자열이 입력되었습니다."),
    WRONG_PURCHASE_UNIT_INPUT(String.format("[ERROR] %d원 단위로 입력해주세요.",Configs.PURCHASE_AMOUNT_UNIT.get())),
    LESS_THAN_MINIMUM(String.format("[ERROR] %d 이상의 값을 입력해주세요.",Configs.MINIMUM_PURCHASE_AMOUNT.get())),
    MORE_THAN_MAXIMUM(String.format("[ERROR] %d 이하의 값을 입력해주세요.",Configs.MAXIMUM_PURCHASE_AMOUNT.get()))
    ;

    private final String message;

    ExceptionMessages(String message) {
        this.message = message;
    }

    public String get() {
        return message;
    }
}
