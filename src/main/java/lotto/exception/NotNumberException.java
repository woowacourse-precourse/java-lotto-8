package lotto.exception;

public class NotNumberException extends BaseException {
    private static final String MESSAGE = "입력이 숫자가 아닙니다.";

    public NotNumberException() {
        super(MESSAGE);
    }
}
