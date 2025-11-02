package lotto.exception;

public class InvalidSeparatorException extends IllegalArgumentException {
    public InvalidSeparatorException() {
        super(ErrorMassage.INVALID_SEPARATOR_EXCEPTION_MESSAGE.getMessage());
    }
}
