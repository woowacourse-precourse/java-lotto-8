package lotto.domain.amount;

public enum BuyAmountRole {

    MAX_BUY_AMOUNT(100000),
    MIN_BUY_AMOUNT(1000),
    REMAIN_VALUE(0);

    private final int number;

    BuyAmountRole(int number) {
        this.number = number;
    }

    public int get() {
        return number;
    }
}
