package lotto.exception;

public class CustomException extends IllegalArgumentException {
    private static final String ERROR_MESSAGE_PREFIX = "[ERROR] ";

    public CustomException(ErrorCode code) {
        super(prefix(code.getMessage()));
    }

    public CustomException(ErrorCode code, Throwable cause) {
        super(prefix(code.getMessage()), cause);
    }

    private static String prefix(String message) {
        return ERROR_MESSAGE_PREFIX + message;
    }
}
