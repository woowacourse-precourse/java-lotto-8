package lotto.exception;

public class DuplicateLottoNumbersException extends BaseException {
    private static final String MESSAGE = "로또 번호에 중복된 값이 있습니다.";

    public DuplicateLottoNumbersException() {
        super(MESSAGE);
    }
}
