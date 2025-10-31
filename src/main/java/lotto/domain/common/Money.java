package lotto.domain.common;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class Money implements Comparable<Money> {
    private static final int SCALE = 6;
    private final BigDecimal money;

    private Money(BigDecimal money) {
        this.money = money.setScale(SCALE, RoundingMode.HALF_UP);
    }

    public static Money from(long money) {
        return new Money(BigDecimal.valueOf(money));
    }

    public static Money from(double money) {
        return new Money(BigDecimal.valueOf(money));
    }

    public static Money zero() {
        return new Money(BigDecimal.ZERO);
    }

    public Money div(Money other) {
        return new Money(this.money.divide(other.money, SCALE, RoundingMode.HALF_UP));
    }

    public Money mul(Money other) {
        return new Money(this.money.multiply(other.money));
    }

    public Money mul(Quantity quantity) {
        return new Money(this.money.multiply(BigDecimal.valueOf(quantity.value())));
    }

    public Money add(Money other) {
        return new Money(this.money.add(other.money));
    }

    public Money sub(Money other) {
        return new Money(this.money.subtract(other.money));
    }

    public Money mod(Money other) {
        return new Money(this.money.remainder(other.money));
    }

    public boolean lt(Money other) {
        return compareTo(other) < 0;
    }

    public BigDecimal value() {
        return money;
    }

    public long longValue() {
        return money.longValue();
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Money money1)) return false;
        return Objects.equals(money, money1.money);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(money);
    }

    @Override
    public int compareTo(Money o) {
        return this.money.compareTo(o.money);
    }
}
