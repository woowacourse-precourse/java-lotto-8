package lotto.constant;

public enum ErrorMessage {

    INPUT_BLANK("입력값을 비워둘 수 없습니다."),
    NOT_POSITIVE_NUMBER("양의 정수여야 합니다."),
    NOT_NUMBER("숫자여야 합니다."),

    INVALID_PURCHASE_AMOUNT("구입 금액은 %d원 단위여야 합니다."),
    ;

    private final String PREFIX = "[ERROR] ";

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage(Object... obj){
        return PREFIX+ message.formatted(obj);
    }
}
