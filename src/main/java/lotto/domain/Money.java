package lotto.domain;

import lotto.domain.constant.Numbers;
import lotto.validator.LottoValidator;

public class Money {
    private final int amount;

    public Money(int amount) {
        LottoValidator.validateMoney(amount);
        this.amount = amount;
    }

    public int amount() {
        return amount;
    }

    public int lottoPrice() {
        return Numbers.LOTTO_PRICE;
    }
}
