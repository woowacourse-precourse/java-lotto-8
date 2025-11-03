package lotto.domain;

import lotto.constant.LottoMessages;
import lotto.constant.LottoRules;

import java.util.Objects;

public class Money {
    private static final int MIN_PURCHASE_AMOUNT = 0;
    private static final int NOT_DIVISIBLE = 0;
    private static final double PERCENT = 100.0;
    private static final int ROUND_SCALE = 100;

    private final int money;

    private Money(int money) {
        validate(money);
        this.money = money;
    }

    public static Money defaultMoney() {
        return new Money(MIN_PURCHASE_AMOUNT);
    }

    private void validate(int money) {
        if (isInvalidAmount(money)) {
            throw new IllegalArgumentException(LottoMessages.moneyError(LottoRules.MONEY_PER_LOTTO));
        }
    }

    public int countOfBuyLotto(){
        return this.money / LottoRules.MONEY_PER_LOTTO;
    }

    public Money sum(Money money) {
        return new Money(this.money + money.money);
    }

    public double calculateProfitRate(Money winningPrize){
        double profitRate = (double) winningPrize.money * PERCENT / this.money;
        return Math.round(profitRate * ROUND_SCALE) / PERCENT;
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
