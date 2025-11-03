package lotto.domain;

public enum LottoPrize {

    FIRST(6, 2_000_000_000),
    SECOND(5, 30_000_000),   // match = 5 and bonus = true
    THIRD(5, 1_500_000),     // match = 5 and bonus = false
    FOURTH(4, 50_000),
    FIFTH(3, 5_000),
    NONE(0, 0);

    private final int matchCount;
    private final int amount;

    LottoPrize(int matchCount, int amount) {
        this.matchCount = matchCount;
        this.amount = amount;
    }

    public static LottoPrize of(int matchCount, boolean hasBonus) {
        if (matchCount == 6) {
            return FIRST;
        }
        if (matchCount == 5) {
            return hasBonus ? SECOND : THIRD;
        }
        if (matchCount == 4) {
            return FOURTH;
        }
        if (matchCount == 3) {
            return FIFTH;
        }
        return NONE;
    }

    public int amount() {
        return amount;
    }
}
