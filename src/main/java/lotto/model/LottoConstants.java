package lotto.model;

public enum LottoConstants {
    LOTTO_START_NUMBER(1),
    LOTTO_LAST_NUMBER(45),
    LOTTO_PRICE(1000),
    LOTTO_LENGTH(6),
    LEAST_PAY_AMOUNT(1000);

    private final Integer number;

    LottoConstants(Integer number) {
        this.number = number;
    }

    public Integer getNumber() {
        return number;
    }
}
