package lotto.domain;

import java.math.BigDecimal;

public class Money {

    private static final long ONE_LOTTO_TICKET_COST = 1_000L;

    private final BigDecimal amount;

    public Money(Long amount) {
        validateMinimum(amount);
        validateThousandUnit(amount);
        this.amount = new BigDecimal(amount);
    }

    private Money(BigDecimal amount) {
        this.amount = amount;
    }

    public Money subtract(Money other) {
        BigDecimal subtractedAmount = this.amount.subtract(other.amount);
        return new Money(subtractedAmount);
    }

    public Money multiply(long multiplier) {
        return new Money(this.amount.multiply(BigDecimal.valueOf(multiplier)));
    }

    public long divide(long divisor) {
        if (divisor == 0L) {
            throw new ArithmeticException("[ERROR] 0으로는 나눌 수 없습니다");
        }
        return this.amount.divide(BigDecimal.valueOf(divisor)).longValue();
    }

    public BigDecimal getAmount() {
        return amount;
    }

    private void validateMinimum(Long amount) {
        if (amount < ONE_LOTTO_TICKET_COST) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 최소 1,000원 이상이어야 합니다");
        }
    }

    private void validateThousandUnit(Long amount) {
        if (amount % ONE_LOTTO_TICKET_COST != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 한다");
        }
    }
}
