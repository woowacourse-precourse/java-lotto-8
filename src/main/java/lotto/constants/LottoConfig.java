package lotto.constants;

public enum LottoConfig {

    LOTTO_PRICE(1_000),
    LOTTO_SIZE(6),
    MIN_NUMBER(1),
    MAX_NUMBER(45);

    private final int value;

    LottoConfig(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
