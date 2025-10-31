package lotto.io.constant;

public enum LottoUnit {

    LOTTO_PRICE(1000),
    LOTTO_LENGTH(6);

    private final int unit;

    LottoUnit(int unit) {
        this.unit = unit;
    }

    public int getUnit() {
        return unit;
    }

}
