package lotto.constant;

public enum ErrorMessage {

    INPUT_BLANK("입력값을 비워둘 수 없습니다."),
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
