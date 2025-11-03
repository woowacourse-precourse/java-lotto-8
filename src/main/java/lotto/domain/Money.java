package lotto.domain;

import lotto.validator.LottoValidator;

public class Money {
    private static final int LOTTO_PRICE = 1000;
    private final int amount;

    public Money(int amount) {
        LottoValidator.validateMoney(amount);
        this.amount = amount;
    }

    public int amount() {
        return amount;
    }

    public int lottoPrice() {
        return LOTTO_PRICE;
    }
}
