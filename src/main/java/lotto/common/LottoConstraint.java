package lotto.common;

public enum LottoConstraint {
    MAX_NUMBER(45),
    MIN_NUMBER(1),
    WINNING_NUMBER_SIZE(6),
    LOTTO_PRICE_UNIT(1000);

    private final int value;

    LottoConstraint(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
