package lotto.domain;

import lotto.view.Message;

public class Money {

    private static final int PRICE_PER_LOTTO = 1000;
    private final int amount;

    public Money(String inputAmount) {
        int parsedAmount = validateNumber(inputAmount);
        validateAmountUnit(parsedAmount);
        this.amount = parsedAmount;
    }

    public int getLottoQuantity() {
        return amount / PRICE_PER_LOTTO;
    }

    public int getAmount() {
        return amount;
    }

    private int validateNumber(String inputAmount) {
        try {
            return Integer.parseInt(inputAmount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(Message.INPUT_TYPE_NUMBER_ERROR.getMessage());
        }
    }

    private void validateAmountUnit(int amount) {
        if (amount <= 0 || amount % PRICE_PER_LOTTO != 0) {
            throw new IllegalArgumentException(Message.INPUT_NUMBER_PRICE_PER_LOTTO_ERROR.getMessage());
        }
    }
}
