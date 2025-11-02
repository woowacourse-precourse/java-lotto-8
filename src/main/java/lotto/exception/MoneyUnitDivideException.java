package lotto.exception;

public class MoneyUnitDivideException extends IllegalArgumentException {
    public MoneyUnitDivideException() {
        super(ErrorMassage.MONEY_UNIT_DIVIDE_EXCEPTION_MESSAGE.getMessage());
    }
}
