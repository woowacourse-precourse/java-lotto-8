package lotto.error;

public class MoneyException extends IllegalArgumentException {
    public MoneyException(ErrorCode errorCode) {
        super(String.format(
                "%s %s",
                ErrorStatus.ERROR.getStatus(),
                errorCode.getMessage())
        );
    }
}
