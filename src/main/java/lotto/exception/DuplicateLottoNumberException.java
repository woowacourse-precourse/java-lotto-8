package lotto.exception;

public class DuplicateLottoNumberException extends LottoException {
    private static final String MESSAGE = "숫자가 중복되었습니다.";

    public DuplicateLottoNumberException() {
        super(MESSAGE);
    }
}
