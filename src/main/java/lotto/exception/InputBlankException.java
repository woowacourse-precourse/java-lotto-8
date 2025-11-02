package lotto.exception;

public class InputBlankException extends IllegalArgumentException {
    public InputBlankException() {
        super(ErrorMassage.INPUT_BLACK_EXCEPTION_MESSAGE.getMessage());
    }
}
