package lotto.exception;

public class InvalidInputException extends CustomException {

    public InvalidInputException(ErrorCode code) {
        super(code);
    }

    public InvalidInputException(ErrorCode code, Throwable cause) {
        super(code, cause);
    }
}
