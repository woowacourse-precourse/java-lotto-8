package lotto.lotto.entity;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class Money {
    private final BigDecimal number;
    private static final BigDecimal PERCENT_100 = BigDecimal.valueOf(100);

    private Money(BigDecimal number) {
        this.number = BigDecimal.valueOf(number.longValue());
    }

    public static Money of(long value) {
        return new Money(BigDecimal.valueOf(value));
    }

    public static Money of(Money value) {
        return new Money(value.number);
    }

    public static Money zero() {
        return new Money(BigDecimal.ZERO);
    }

    public Money multiply(int multiplier) {
        BigDecimal number = this.number.multiply(BigDecimal.valueOf(multiplier));
        return new Money(number);
    }

    public Money add(Money other) {
        BigDecimal number = this.number.add(other.number);
        return new Money(number);
    }

    public long divide(Money divisor) {
        return this.number.divide(divisor.number).longValue();
    }

    public double calculateRateOfReturn(Money totalInvestment) {
        BigDecimal rate = this.number.multiply(PERCENT_100)
                .divide(totalInvestment.number, 1, RoundingMode.HALF_UP);

        return rate.doubleValue();
    }

    public long longValue() {
        return this.number.longValue();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Money money = (Money) o;
        return Objects.equals(number, money.number);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(number);
    }
}
