package lotto.domain;

import lotto.exception.ErrorMessage;

public class LottoPurchaseAmount {
    private static final int LOTTO_PRICE = 1000;
    private final int amount;

    private LottoPurchaseAmount(int amount) {
        validate(amount);
        this.amount = amount;
    }

    public static LottoPurchaseAmount from(String input) {
        try {
            return new LottoPurchaseAmount(Integer.parseInt(input));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_PURCHASE_AMOUNT_NOT_NUMBER);
        }
    }

    public int getAmount() {
        return amount;
    }

    public int calculateLottoCount() {
        return amount / LOTTO_PRICE;
    }

    private void validate(int amount) {
        if (isAmountNegative(amount)) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_PURCHASE_AMOUNT_NEGATIVE);
        }
        if (isInvalidPurchaseAmount(amount)) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_INVALID_PURCHASE_AMOUNT);
        }
    }

    private boolean isAmountNegative(int amount) {
        return amount < 0;
    }

    private boolean isInvalidPurchaseAmount(int amount) {
        return amount % LOTTO_PRICE != 0;
    }
}
