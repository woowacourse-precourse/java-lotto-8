package lotto.domain;

import lotto.exception.ErrorMessage;

public class PurchaseAmount {
    private static final int LOTTO_PRICE = 1_000;

    private final int purchaseAmount;

    public PurchaseAmount(int purchaseAmount) {
        validate(purchaseAmount);
        this.purchaseAmount = purchaseAmount;
    }

    private void validate(int purchaseAmount) {
        if (purchaseAmount <= 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_AMOUNT_VALUE.getMessage());
        }

        if (purchaseAmount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_AMOUNT_VALUE.getMessage());
        }
    }

    public int calculateLottoCount() {
        return purchaseAmount / LOTTO_PRICE;
    }

    public double calculateProfitRate(int totalPrize) {
        return (double) totalPrize / purchaseAmount * 100;
    }
}
