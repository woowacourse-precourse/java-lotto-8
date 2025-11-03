package lotto.domain.lotto;

public enum LottoAttribute {
    COUNT(6),
    MIN(1),
    MAX(45);

    private final int value;

    LottoAttribute(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
