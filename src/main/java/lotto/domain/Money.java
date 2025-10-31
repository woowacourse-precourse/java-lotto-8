package lotto.domain;

public record Money(int amount) {
    private static final int PRICE_PER_TICKET = 1_000;
    private static final int MIN_PURCHASE_AMOUNT = 1;

    public Money {
        validate(amount);
    }

    public int calculateLottoCount() {
        return amount / PRICE_PER_TICKET;
    }

    private void validate(int amount) {
        validatePositive(amount);
        validateThousandUnit(amount);
    }

    private void validatePositive(int amount) {
        if (amount < MIN_PURCHASE_AMOUNT) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 0원보다 커야 합니다.");
        }
    }

    private void validateThousandUnit(int amount) {
        if (amount % PRICE_PER_TICKET != 0) {
            throw new IllegalArgumentException("{ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
    }
}
