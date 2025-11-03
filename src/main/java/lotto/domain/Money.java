package lotto.domain;

import lotto.util.ErrorMessage;

public class Money {
    private static final int ticket_price = 1000;
    private final int amount;

    private Money(int amount) {
        validate(amount);
        this.amount = amount;
    }

    public static Money from(int amount) {
        return new Money(amount);
    }

    public int totalAmount() {
        return amount;
    }

    private void validate(int amount) {
        if (amount < ticket_price) {
            throw new IllegalArgumentException(ErrorMessage.AMOUNT_MIN_1000.getMessage());
        }
        if (amount % ticket_price != 0) {
            throw new IllegalArgumentException(ErrorMessage.AMOUNT_UNIT_1000.getMessage());
        }
    }

    public int calculateTicketCount() {
        return amount / ticket_price;
    }
}
