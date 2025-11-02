package lotto.domain;

import lotto.exception.ErrorMessage;

public class PurchaseAmount {
    private static final int LOTTO_PRICE = 1_000;
    private static final int LOTTO_MAX_PRICE = 100_000;

    private final int purchaseAmount;

    public PurchaseAmount(int purchaseAmount) {
        validate(purchaseAmount);
        this.purchaseAmount = purchaseAmount;
    }

    private void validate(int purchaseAmount) {
        if (purchaseAmount <= 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_AMOUNT_VALUE.getMessage());
        }

        if (purchaseAmount > LOTTO_MAX_PRICE) {
            throw new IllegalArgumentException(ErrorMessage.EXCEED_MAX_AMOUNT.getMessage());
        }

        if (purchaseAmount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_AMOUNT_VALUE.getMessage());
        }
    }

    public int calculateLottoCount() {
        return purchaseAmount / LOTTO_PRICE;
    }

    public double calculateProfitRate(int totalPrize) {
        double rate = (double) totalPrize / purchaseAmount * 100;
        return Math.round(rate * 10) / 10.0;
    }
}
