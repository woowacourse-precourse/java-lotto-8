package lotto.exception;

public class NumbersSizeException extends IllegalArgumentException {
    public NumbersSizeException() {
        super(ErrorMassage.NUMBER_SIZE_EXCEPTION_MESSAGE.getMessage());
    }
}
