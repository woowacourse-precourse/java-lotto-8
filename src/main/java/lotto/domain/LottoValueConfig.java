package lotto.domain;

public enum LottoValueConfig {
    MIN_NUMBER(1),
    MAX_NUMBER(45),
    LOTTO_SIZE(6),
    LOTTO_PRICE(1000);

    private final int value;

    LottoValueConfig(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
