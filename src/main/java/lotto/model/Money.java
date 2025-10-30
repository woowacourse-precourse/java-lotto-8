package lotto.model;

import lotto.common.exception.ErrorMessage;

public record Money(long value) {

    private static final long PRICE_PER_TICKET = 1_000L;

    public Money {
        validate(value);
    }

    public int tickets() {
        return (int) (value / PRICE_PER_TICKET);
    }

    private void validate(long value) {
        validatePositiveAmount(value);
        validateUnit(value);
    }

    private void validatePositiveAmount(long value) {
        if (value <= 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_MONEY_AMOUNT.message());
        }
    }

    private void validateUnit(long value) {
        if (value % PRICE_PER_TICKET != 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_MONEY_UNIT.message());
        }
    }
}