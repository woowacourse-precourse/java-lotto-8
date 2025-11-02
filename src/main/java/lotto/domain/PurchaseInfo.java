package lotto.domain;

import lotto.exception.ErrorMessage;

public class PurchaseInfo {
    private static final int LOTTO_PRICE = 1_000;
    private final long amount;
    private final int tickerCount;

    public PurchaseInfo(long amount) {
        validate(amount);
        this.amount = amount;
        this.tickerCount = (int) (amount / LOTTO_PRICE);
    }

    private void validate(long amount) {
        if (amount < LOTTO_PRICE) {
            throw new IllegalArgumentException(ErrorMessage.MONEY_LESS_THAN_STANDARD.getErrorMessage());
        }
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ErrorMessage.MONEY_NOT_DIVIDABLE.getErrorMessage());
        }
    }

    public long getAmount() {
        return amount;
    }

    public int getTickerCount() {
        return tickerCount;
    }
}
