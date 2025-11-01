package lotto.domain;

public record Money(
        int won
) {
    private static final int MIN_COST = 0;

    public Money {
        validateRange(won);
    }

    private void validateRange(int won) {
        if (won < MIN_COST) {
            throw new IllegalArgumentException(String.format("금액은 %d부터 가능합니다.", MIN_COST));
        }
    }
}
