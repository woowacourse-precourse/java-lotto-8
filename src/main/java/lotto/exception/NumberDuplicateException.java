package lotto.exception;

public class NumberDuplicateException extends IllegalArgumentException {
    public NumberDuplicateException() {
        super(ErrorMassage.NUMBER_DUPLICATION_EXCEPTION_MESSAGE.getMessage());
    }
}
