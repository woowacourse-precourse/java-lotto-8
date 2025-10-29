package lotto.valid.domain;

import lotto.valid.error.ErrorMessage;

public class PurchaseAmount {

    private static final int UNIT = 1000;

    private final int amount;

    public PurchaseAmount(int amount) {
        validatePositive(amount);
        validateUnit(amount);
        this.amount = amount;
    }

    private void validatePositive(int amount) {
        if (amount <= 0) {
            throw ErrorMessage.INVALID_AMOUNT.exception();
        }
    }

    private void validateUnit(int amount) {
        if (amount % UNIT != 0) {
            throw ErrorMessage.INVALID_AMOUNT.exception(); //1000으로 나눈 것
        }
    }

    public int getAmount() {
        return amount;
    }

    public int getCountOfTickets() { // 몇 장 살 수 있는지
        return amount / UNIT;
    }
}
