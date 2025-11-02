package lotto.exception;

public class InvalidNumberFormatException extends LottoException {
    private static final String MESSAGE = "당첨 번호는 숫자만 가능합니다.";

    public InvalidNumberFormatException() {
        super(MESSAGE);
    }
}
