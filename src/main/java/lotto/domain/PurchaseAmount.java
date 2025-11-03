package lotto.domain;

import lotto.global.error.ErrorMessage;

public class PurchaseAmount {
    private static final int LOTTO_PRICE = 1000;
    private final int amount;

    public PurchaseAmount(String input) {
        int parsedAmount = validateAndParse(input);
        validateDivisibility(parsedAmount);
        this.amount = parsedAmount;
    }

    private int validateAndParse(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.PURCHASE_AMOUNT_NOT_A_NUMBER.getMessage());
        }
    }

    private void validateDivisibility(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(ErrorMessage.PURCHASE_AMOUNT_ZERO_OR_LESS.getMessage());
        }
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ErrorMessage.PURCHASE_AMOUNT_NOT_DIVISIBLE.getMessage());
        }
    }

    public int getAmount() {
        return amount;
    }

    public int getLottoCount() {
        return amount / LOTTO_PRICE;
    }
}
