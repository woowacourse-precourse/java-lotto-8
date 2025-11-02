package lotto.exception;

public class InvalidPurchaseAmountException extends LottoException {
    private static final String MESSAGE = "구입 금액은 1000원으로 나누어 떨어져야 합니다.";

    public InvalidPurchaseAmountException() {
        super(MESSAGE);
    }
}
