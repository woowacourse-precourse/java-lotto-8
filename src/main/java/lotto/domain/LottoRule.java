package lotto.domain;

public enum LottoRule {
    LOTTO_PRICE(1000),
    NUMBER_COUNT_LIMIT(6),
    MIN_NUMBER(1),
    MAX_NUMBER(45);

    private final int value;

    LottoRule(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

}
