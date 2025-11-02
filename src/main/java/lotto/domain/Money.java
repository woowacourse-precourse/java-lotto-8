package lotto.domain;

public class Money {
    private static final int ticket_price = 1000;
    private final int amount;

    private Money(int amount) {
        validate(amount);
        this.amount = amount;
    }

    public static Money from(int amount) {
        return new Money(amount);
    }

    private void validate(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 이상이어야 합니다.");
        }
        if (amount % ticket_price != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
    }

    public int calculateTicketCount() {
        return amount / ticket_price;
    }

    //임시 출력 확인용
    @Override
    public String toString() {
        return amount + "원";
    }
}
