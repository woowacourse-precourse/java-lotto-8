package lotto.domain.model;

public final class Money {
    private static final long PRICE_PER_TICKET = 1_000L;

    private final long amount;

    private Money(long amount) {
        this.amount = amount;
    }

    public static Money of(long amount) {
        validatePositive(amount);
        validateUnit(amount);
        return new Money(amount);
    }

    private static void validatePositive(long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("구입 금액은 양의 정수여야 합니다.");
        }
    }

    private static void validateUnit(long amount) {
        if (amount % PRICE_PER_TICKET != 0) {
            throw new IllegalArgumentException("구입 금액은 1,000원 단위여야 합니다.");
        }
    }

    public long value() {
        return amount;
    }

    public int tickets() {
        long count = amount / PRICE_PER_TICKET;
        return (int) count;
    }
}
