package lotto.exception;

public class LottoException extends IllegalArgumentException {
    private LottoException(String message) {
        super(message);
    }

    public static LottoException from(ExceptionMessage exceptionMessage, Object... args) {
        return new LottoException(String.format(exceptionMessage.message(), args));
    }
}
