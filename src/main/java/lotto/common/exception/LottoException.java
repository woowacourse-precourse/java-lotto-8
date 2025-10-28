package lotto.common.exception;

public class LottoException extends IllegalArgumentException {

    private static final String MESSAGE_PREFIX = "[ERROR] ";

    public LottoException(final ErrorMessage message) {
        super(MESSAGE_PREFIX + message.getValue());
    }
}
