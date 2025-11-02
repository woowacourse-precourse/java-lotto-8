package lotto.domain.model;

public final class Money {
    private static final long PRICE_PER_TICKET = 1_000L;

    private static final String MSG_NON_POSITIVE = "구입 금액은 양의 정수여야 합니다.";
    private static final String MSG_NOT_THOUSAND_UNIT = "구입 금액은 1,000원 단위여야 합니다.";
    private static final String MSG_TICKET_OVERFLOW = "구입 장수가 표현 범위를 초과합니다.";

    private final long amount;

    private Money(long amount) {
        this.amount = amount;
    }

    public static Money of(long amount) {
        validatePositive(amount);
        validateThousandUnit(amount);
        return new Money(amount);
    }

    private static void validatePositive(long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(MSG_NON_POSITIVE);
        }
    }

    private static void validateThousandUnit(long amount) {
        if (amount % PRICE_PER_TICKET != 0) {
            throw new IllegalArgumentException(MSG_NOT_THOUSAND_UNIT);
        }
    }

    public long value() {
        return amount;
    }

    public int tickets() {
        long count = amount / PRICE_PER_TICKET;
        if (count > Integer.MAX_VALUE) {
            throw new IllegalStateException(MSG_TICKET_OVERFLOW);
        }
        return (int) count;
    }
}
