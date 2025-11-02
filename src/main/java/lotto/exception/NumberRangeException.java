package lotto.exception;

public class NumberRangeException extends IllegalArgumentException {
    public NumberRangeException() {
        super(ErrorMassage.NUMBER_RANGE_EXCEPTION_MESSAGE.getMessage());
    }
}
