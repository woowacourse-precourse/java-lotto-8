package lotto.error;

public class GameException extends IllegalStateException{
    public GameException(ErrorCode errorCode) {
        super(String.format(
                "%s %s",
                ErrorStatus.ERROR.getStatus(),
                errorCode.getMessage())
        );
    }
}
