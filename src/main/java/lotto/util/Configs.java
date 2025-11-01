package lotto.util;

public enum Configs {

    PURCHASE_AMOUNT_UNIT(1000),
    MINIMUM_PURCHASE_AMOUNT(PURCHASE_AMOUNT_UNIT.get()),
    MAXIMUM_PURCHASE_AMOUNT(Integer.MAX_VALUE),
    MIN_LOTTO_NUMBER(1),
    MAX_LOTTO_NUMBER(45),
    ;

    private final int value;

    Configs(int value) {
        this.value = value;
    }

    public int get() {
        return value;
    }
}
