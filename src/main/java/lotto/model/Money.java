package lotto.model;

import lotto.error.ErrorMessages;
import lotto.util.LottoConstants;

import static lotto.util.LottoConstants.PRICE;

public final class Money {
    private final int amount;

    private Money(int amount) {
        this.amount = amount;
    }

    public static Money of(int amount) {
        validate(amount);
        return new Money(amount);
    }

    private static void validate(int amount) {
        if (amount <= 0 || amount % LottoConstants.PRICE != 0) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_PURCHASE_AMOUNT);
        }
    }

    public int amount() {
        return amount;
    }

    public int ticketCount() {
        return amount / PRICE;
    }
}
