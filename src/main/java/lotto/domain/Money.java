package lotto.domain;

public final class Money {
    public static final int LOTTO_PRICE = 1000;
    private final int amount;

    private Money(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("[ERROR] 구입 금액은 양수여야 합니다.");
        if (amount % LOTTO_PRICE != 0) throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        this.amount = amount;
    }

    public static Money of(int amount) { return new Money(amount); }
    public int amount() { return amount; }
    public int countByPrice() { return amount / LOTTO_PRICE; }
}