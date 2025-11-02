package lotto.domain;

import lotto.ExceptionMessage;

public class Money {
    private static final int LOTTO_TICKET_PRICE = 1000;
    private static final int MAX_PURCHASE_AMOUNT = 200000;

    private final int purchaseAmount;

    public Money(int purchaseAmount) {
        validatePurchaseAmount(purchaseAmount);
        this.purchaseAmount = purchaseAmount;
    }

    public int getLottoCount() {
        return purchaseAmount / LOTTO_TICKET_PRICE;
    }

    public int getPurchaseAmount() {
        return purchaseAmount;
    }

    private void validatePurchaseAmount(int purchaseAmount) {
        validateNonNegative(purchaseAmount);
        validateMinPurchaseAmount(purchaseAmount);
        validateMaxPurchaseAmount(purchaseAmount);
        validateThousandUnit(purchaseAmount);
    }

    private void validateNonNegative(int purchaseAmount) {
        if (purchaseAmount < 0) {
            throw new IllegalArgumentException(ExceptionMessage.INVALID_NEGATIVE_PURCHASE_AMOUNT);
        }
    }

    private void validateMinPurchaseAmount(int purchaseAmount) {
        if (purchaseAmount < LOTTO_TICKET_PRICE) {
            throw new IllegalArgumentException(ExceptionMessage.BELOW_MINIMUM_PURCHASE_AMOUNT);
        }
    }

    private void validateMaxPurchaseAmount(int purchaseAmount) {
        if (purchaseAmount > MAX_PURCHASE_AMOUNT) {
            throw new IllegalArgumentException(ExceptionMessage.ABOVE_MAXIMUM_PURCHASE_AMOUNT);
        }
    }

    private void validateThousandUnit(int purchaseAmount) {
        if (purchaseAmount % LOTTO_TICKET_PRICE != 0) {
            throw new IllegalArgumentException(ExceptionMessage.NON_THOUSAND_UNIT_AMOUNT);
        }
    }
}
