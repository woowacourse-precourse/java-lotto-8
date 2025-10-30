package lotto.domain;

public class PurchaseAmount {
    private final Money amount;

    private PurchaseAmount(Money amount) {
        validate(amount);
        this.amount = amount;
    }

    public static PurchaseAmount from(Money amount) {
        return new PurchaseAmount(amount);
    }

    private void validate(Money amount) {
        if (amount.getAmount() / 1000 < 1 || amount.getAmount() % 1000 != 0) {
            throw new IllegalArgumentException("1,000원 단위로 입력해야 합니다.");
        }
    }
}
