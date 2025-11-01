package lotto.domain;

public class Money {
    private final int money;

    public Money(int money) {
        validate(money);
        this.money = money;
    }

    private void validate(int money) {
        if (money <= 0) {
            throw new IllegalArgumentException("[ERROR]");
        }
        if (money % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR]");
        }
    }
}
