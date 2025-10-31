package lotto.constant;

public enum ErrorMessage {

    INPUT_BLANK("입력값이 null이거나 빈 문자열입니다.")
    ;

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return "[ERROR] " + message;
    }
}
