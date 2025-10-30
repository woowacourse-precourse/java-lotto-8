package lotto.domain;

public class Money {
    private final long amount;

    private Money(long amount) {
        validate(amount);
        this.amount = amount;
    }

    public static Money from(String input) {
        try {
            long amount = Long.parseLong(input);
            return new Money(amount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자만 입력할 수 있습니다.",e);
        }
    }

    private void validate(long amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("금액은 음수가 될 수 없습니다.");
        }
    }

    public long getAmount() {
        return amount;
    }
}
