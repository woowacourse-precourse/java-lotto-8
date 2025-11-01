package lotto.domain.vo;

import lotto.exception.ErrorCode;
import lotto.exception.InvalidInputException;

public class Money {
    public static final int LOTTO_PRICE = 1_000;

    private final int amount;

    public Money(int amount) {
        validatePositive(amount);
        validateUnit(amount);
        this.amount = amount;
    }

    private void validatePositive(int amount) {
        if (amount <= 0) {
            throw new InvalidInputException(ErrorCode.INVALID_MONEY_POSITIVE);
        }
    }

    private void validateUnit(int amount) {
        if (amount % LOTTO_PRICE != 0) {
            throw new InvalidInputException(ErrorCode.INVALID_MONEY_UNIT);
        }
    }

    public int value() {
        return amount;
    }

    public int lottoCount() {
        return amount / LOTTO_PRICE;
    }
}

