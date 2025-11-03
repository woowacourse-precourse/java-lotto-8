package lotto.util.exception;

public enum UtilErrorMessage {
    NOT_NUMBER("[ERROR] 숫자가 아닌 값은 입력할 수 없습니다."),
    ;

    private final String message;

    UtilErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
