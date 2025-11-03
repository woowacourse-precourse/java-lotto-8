package lotto.game;

import java.util.Objects;
import lotto.error.ErrorCode;
import lotto.error.MoneyException;

public class Money implements Comparable<Money> {

    private static final int VALID_MONEY_UNIT = 1000;

    private final long amount;

    public Money(long amount) {
        validate(amount);
        this.amount = amount;
    }

    public Double calculateProfitRatio(Money purchaseAmount) {
        return (double) this.amount / (double) purchaseAmount.amount * 100;
    }

    public Money add(Money otherAmount) {
        return new Money(this.amount + otherAmount.amount);
    }

    public Money multiply(long otherAmount) {
        return new Money(this.amount * otherAmount);
    }

    public Long divideBy(Money otherAmount) {
        return this.amount / otherAmount.amount;
    }

    public Boolean isLessThan(Money otherAmount) {
        return this.amount < otherAmount.amount;
    }

    @Override
    public String toString() {
        return String.format("%,d", amount);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Money money = (Money) obj;
        return amount == money.amount;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(amount);
    }

    @Override
    public int compareTo(Money otherMoney) {
        return Long.compare(amount, otherMoney.amount);
    }

    private void validate(long amount) {
        if(amount < 0) {
            throw new MoneyException(ErrorCode.NEGATIVE_MONEY);
        }
        if(amount % VALID_MONEY_UNIT != 0) {
            throw new MoneyException(ErrorCode.INVALID_MONEY_UNIT);
        }
    }

}
