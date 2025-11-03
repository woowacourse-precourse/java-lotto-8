package lotto.model;

public class Money {

    private static final int UNIT = 1000;
    private int amount;

    public Money(int amount) {
        validate(amount);
        this.amount = amount;
    }

    private void validate(int amount) {
        if (amount % UNIT != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
    }

    public int ticketCount() {
        return amount / UNIT;
    }

    public int getAmount() {
        return amount;
    }
}
