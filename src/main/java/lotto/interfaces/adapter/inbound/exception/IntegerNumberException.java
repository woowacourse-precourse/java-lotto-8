package lotto.interfaces.adapter.inbound.exception;

public class IntegerNumberException extends InputException {
    private static final String DEFAULT_MESSAGE = "정수 입력이 잘못되었습니다 다시 입력해주세요.";

    public IntegerNumberException(String message) {
        super(DEFAULT_MESSAGE.concat(" input=%s".formatted(message)));
    }
}
