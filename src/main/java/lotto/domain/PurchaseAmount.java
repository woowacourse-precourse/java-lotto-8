package lotto.domain;

public class PurchaseAmount {
    private final long amount;

    private PurchaseAmount(long amount) {
        validate(amount);
        this.amount = amount;
    }

    public static PurchaseAmount from(String input) {
        try {
            long amount = Long.parseLong(input);
            return new PurchaseAmount(amount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자만 입력할 수 있습니다.", e);
        }
    }

    public long getAmount() {
        return amount;
    }

    private void validate(long amount) {
        if (amount / 1000 < 1 || amount % 1000 != 0) {
            throw new IllegalArgumentException("1,000원 단위로 입력해야 합니다.");
        }
    }
}
