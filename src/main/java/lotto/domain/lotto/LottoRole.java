package lotto.domain.lotto;

public enum LottoRole {

    LOTTO_NUMBER_MIN_RANGE(1),
    LOTTO_NUMBER_MAX_RANGE(45),
    LOTTO_FORMAT_COUNT(6),
    LOTTO_UNIT_PRICE(1000);

    private final int number;

    LottoRole(int number) {
        this.number = number;
    }

    public int get() {
        return number;
    }
}
