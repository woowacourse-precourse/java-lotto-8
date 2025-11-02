package lotto.exception;

abstract class BaseException extends IllegalArgumentException {
    private static final String MESSAGE_PREFIX = "[ERROR] ";

    BaseException(String message) {
        super(MESSAGE_PREFIX + message);
    }
}
