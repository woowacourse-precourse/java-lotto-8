package lotto.exception;

public class IncludeCharException extends IllegalArgumentException {
    public IncludeCharException() {
        super(ErrorMassage.INCLUDE_CHAR_EXCEPTION_MESSAGE.getMessage());
    }
}
