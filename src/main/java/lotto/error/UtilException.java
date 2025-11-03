package lotto.error;

public class UtilException extends IllegalArgumentException {
    public UtilException(String message) {
        super(String.format(
                "%s %s",
                ErrorStatus.ERROR.getStatus(),
                message)
        );
    }
}
