package lotto.view.exception;

public enum InputErrorMessages {
    BLANK_VALUE("[ERROR] 빈 값은 입력할 수 없습니다.");

    private final String message;

    InputErrorMessages(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
