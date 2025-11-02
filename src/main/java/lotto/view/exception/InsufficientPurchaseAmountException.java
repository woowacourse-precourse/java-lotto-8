package lotto.view.exception;

import lotto.view.message.InputError;

public class InsufficientPurchaseAmountException extends InputException {
  public InsufficientPurchaseAmountException() {
    super(InputError.INSUFFICIENT_PURCHASE_AMOUNT_NUMBER);
  }
}
