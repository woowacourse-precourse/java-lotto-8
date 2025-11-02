package lotto.exception;

public class MoneyZeroException extends IllegalArgumentException {
    public MoneyZeroException() {
        super(ErrorMassage.MONEY_ZERO_EXCEPTION_MESSAGE.getMessage());
    }
}
