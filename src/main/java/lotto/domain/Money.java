package lotto.domain;

import java.util.Objects;

public class Money {
    private final static long MIN_PRICE = 0;
    public static int PRICE_PER_LOTTO = 1000;

    private final long amount;

    private Money(long amount) {
        validateAmount(amount);
        this.amount = amount;
    }

    private Money(String amount) {
        long parsedAmount = validateString(amount);
        validateAmount(parsedAmount);
        this.amount = parsedAmount;
    }


    private long validateString(String amount) {
        if (amount == null || amount.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 금액은 공백일 수 없습니다");
        }

        long parsedAmount;
        try {
            parsedAmount = Long.parseLong(amount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 금액은 숫자여야 합니다");
        }

        return parsedAmount;
    }

    private void validateAmount(long amount) {
        if (amount < MIN_PRICE) {
            throw new IllegalArgumentException("[ERROR] 금액은 양수여야 합니다");
        }
        if (amount % PRICE_PER_LOTTO != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 로또 가격의 배수여야 합니다");
        }
    }

    public static Money from(String amount) {

        return new Money(amount);
    }

    public static Money from(long amount) {
        return new Money(amount);
    }

    public Money add(Money other) {
        return new Money(this.amount + other.amount);
    }

    public long divide(Money other) {
        return this.amount / other.amount;
    }

    public double rate(Money other) {
        return (double)this.amount / (double)other.amount * 100.0;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Money money = (Money) o;
        return amount == money.amount;
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount);
    }
}
