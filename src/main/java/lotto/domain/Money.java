package lotto.domain;

import lotto.validator.LottoValidator;

public class Money {
    int lottoPrice = 1000;
    int amount;

    public Money(int amount) {
        LottoValidator.validateMoney(amount);
        this.amount = amount;
    }

    public int amount() {
        return amount;
    }

    public int lottoPrice() {
        return lottoPrice;
    }
}
