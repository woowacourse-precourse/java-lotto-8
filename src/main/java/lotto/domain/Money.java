package lotto.domain;

public class Money {
    private static final int UNIT = 1_000;

    private final int amount;

    public Money(int amount) {
        validate(amount);
        this.amount = amount;
    }

    private void validate(int amount) {
        if (amount <= 0 || amount % UNIT != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
    }

    public int amount() {
        return amount;
    }

    public int ticketCount() {
        return amount / UNIT;
    }
}
