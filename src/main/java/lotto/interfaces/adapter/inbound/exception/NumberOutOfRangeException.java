package lotto.interfaces.adapter.inbound.exception;

public class NumberOutOfRangeException extends InputException {
    private static final String DEFAULT_MESSAGE = "해당 숫자 범위를 초과 하였습니다 다시 입력해주세요.";
    public NumberOutOfRangeException(String message) {
        super(DEFAULT_MESSAGE.concat(" input=%s".formatted(message)));
    }
}
