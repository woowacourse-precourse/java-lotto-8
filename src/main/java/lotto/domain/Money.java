package lotto.domain;

import static lotto.constants.ErrorMessage.INVALID_MINIMUM_AMOUNT;
import static lotto.constants.ErrorMessage.INVALID_MONEY_UNIT;
import static lotto.constants.ErrorMessage.INVALID_POSITIVE_NUMBER;
import static lotto.constants.LottoPrice.MINIMUM_AMOUNT;
import static lotto.constants.LottoPrice.PRICE;

public class Money {
    private final int amount;

    public Money(int amount) {
        validateAmount(amount);
        this.amount = amount;
    }

    public int calculateLottoCount() {
        return amount / PRICE;
    }

    public int getAmount() {
        return amount;
    }

    private void validateAmount(int amount) {
        validatePositive(amount);
        validateMinimumAmount(amount);
        validateUnit(amount);
    }

    private void validatePositive(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(INVALID_POSITIVE_NUMBER);
        }
    }

    private void validateMinimumAmount(int amount) {
        if (amount < MINIMUM_AMOUNT) {
            throw new IllegalArgumentException(INVALID_MINIMUM_AMOUNT);
        }
    }

    private void validateUnit(int amount) {
        if (amount % PRICE != 0) {
            throw new IllegalArgumentException(INVALID_MONEY_UNIT);
        }
    }
}
