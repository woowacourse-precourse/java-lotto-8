package lotto.domain.vo;

import lotto.exception.ErrorMessage;

public class PurchasePrice {

    private static final int UNIT = 1_000;
    private final int value;

    public PurchasePrice(int value) {
        if (value < UNIT || value % UNIT != 0) {
            throw new IllegalArgumentException(ErrorMessage.INPUT_AMOUNT_INVALID.toString());
        }
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public int IssueCount() {
        return value / UNIT;
    }
}
