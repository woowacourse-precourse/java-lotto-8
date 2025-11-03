package lotto.lotto.entity;

import java.math.BigDecimal;

public class Money {
    private final BigDecimal value;

    private Money(BigDecimal value) {
        this.value = value;
    }

    public static Money of(long value) {
        return new Money(BigDecimal.valueOf(value));
    }

    public long divide(Money divisor) {
        return this.value.divide(divisor.value).longValue();
    }

}
