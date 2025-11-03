package lotto.domain;

import lotto.common.ErrorMessage;

public class PurchaseAmount {
    private static final int LOTTO_UNIT_PRICE = 1000;
    private final int amount;

    public PurchaseAmount(int amount) {
        validateAmount(amount);
        this.amount = amount;
    }

    private void validateAmount(int amount) {
        validatePositive(amount);
        validateUnit(amount);
    }

    private void validatePositive(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_PURCHASE_AMOUNT_POSITIVE.getMessage());
        }
    }

    private void validateUnit(int amount) {
        if (amount % LOTTO_UNIT_PRICE != 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_PURCHASE_AMOUNT_UNIT.getMessage());
        }
    }

    public int calculateLottoCount() {
        return amount / LOTTO_UNIT_PRICE;
    }

    public double calculateRateOfReturn(long totalPrize) {
        return (double) totalPrize / amount * 100;
    }
}
