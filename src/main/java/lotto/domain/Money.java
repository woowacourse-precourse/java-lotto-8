package lotto.domain;

import lotto.constant.LottoMessages;
import lotto.constant.LottoRules;

import java.util.Objects;

public class Money {
    private static final int MIN_PURCHASE_AMOUNT = 0;
    private static final int NOT_DIVISIBLE = 0;

    private final int money;

    private Money(int money) {
        validate(money);
        this.money = money;
    }

    private void validate(int money) {
        if (isInvalidAmount(money)) {
            throw new IllegalArgumentException(LottoMessages.moneyError(LottoRules.MONEY_PER_LOTTO));
        }
    }

    public int countOfBuyLotto(){
        return this.money / LottoRules.MONEY_PER_LOTTO;
    }

    private static boolean isInvalidAmount(int money) {
        return money < MIN_PURCHASE_AMOUNT || money % 1000 != NOT_DIVISIBLE;
    }

    public static Money from(int money) {
        return new Money(money);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Money money1 = (Money) o;
        return money == money1.money;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(money);
    }
}
