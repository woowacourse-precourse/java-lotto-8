package lotto.domain;

import lotto.util.InputChecker;

import static lotto.message.ExceptionMessage.AMOUNT_NUMBER_EXCEPTION_MESSAGE;

public class Amount {
    private int money;

    public Amount(String amountInput) {
        validate(amountInput);
        this.money = Integer.parseInt(amountInput);
    }

    private void validate(String amountInput) {
        InputChecker.isEmpty(amountInput);
        try {
            amountConditionCheck(amountInput);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(AMOUNT_NUMBER_EXCEPTION_MESSAGE.getMessage());
        }
    }

    private void amountConditionCheck(String amountInput) {
        int amount = Integer.parseInt(amountInput);
        if (amount <= 0) {
            throw new IllegalArgumentException(AMOUNT_NUMBER_EXCEPTION_MESSAGE.getMessage());
        } else if (amount % 1000 != 0) {
            throw new IllegalArgumentException(AMOUNT_NUMBER_EXCEPTION_MESSAGE.getMessage());
        }
    }

    public int getCount() {
        return this.money / 1000;
    }
}
