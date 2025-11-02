package lotto.domain;

import lotto.exception.ErrorMessage;

public class PurchaseAmount {

    private static final int PURCHASE_AMOUNT_UNIT = 1000;
    private static final int MINIMUM_AMOUNT = 1000;

    private final int purchaseAmount;

    private PurchaseAmount(int purchaseAmount) {
        this.purchaseAmount = purchaseAmount;
    }

    public static PurchaseAmount from(Integer input) {
        validateNotNull(input);
        PurchaseAmount purchaseAmount = new PurchaseAmount(input);
        purchaseAmount.validateLessThanMinimum();
        purchaseAmount.validateUnit();
        return purchaseAmount;
    }

    public int value() {
        return purchaseAmount;
    }

    public int quantity() {
        return purchaseAmount / PURCHASE_AMOUNT_UNIT;
    }

    private static void validateNotNull(Integer amount) {
        if (amount == null) {
            throw new IllegalArgumentException(ErrorMessage.MONEY_NOT_NUMBER.message());
        }
    }

    private void validateLessThanMinimum() {
        if (purchaseAmount < MINIMUM_AMOUNT) {
            throw new IllegalArgumentException(ErrorMessage.MONEY_BELOW_MINIMUM.message());
        }
    }

    private void validateUnit() {
        if (purchaseAmount % PURCHASE_AMOUNT_UNIT != 0) {
            throw new IllegalArgumentException(ErrorMessage.MONEY_NOT_MULTIPLE_OF_UNIT.message());
        }
    }
}
