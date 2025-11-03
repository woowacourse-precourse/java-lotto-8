package lotto.domain;

public class Money {
    private static final int LOTTO_PRICE = 1000;
    private final int amount;

    public Money(int amount) {
        validate(amount);
        this.amount = amount;
    }

    private void validate(int amount) {
        if (amount < LOTTO_PRICE) {
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 1000원 이상이어야 합니다.");
        }
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 1000원 단위여야 합니다.");
        }
    }

    public int getAmount() {
        return amount;
    }

    public int getTicketCount() {
        return amount / LOTTO_PRICE;
    }

    public double calculateRate(int totalPrize) {
        return (double) totalPrize / amount * 100;
    }
}