package lotto.Error;

public enum Error {
    INPUT_EMPTY("입력값이 비어있습니다."),
    DUPLICATE_NUMBER("중복된 숫자 있습니다."),
    NONE_NUMERIC("숫자를 입력해주세요.");

    private final String message;

    Error(String message) {
        this.message = message;
    }

    public String getMessage() {
        return "[ERROR] " + message;
    }
}
