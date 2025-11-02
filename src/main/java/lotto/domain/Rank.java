package lotto.domain;

public enum Rank {

    SIX(6, false, 2000000000),
    FIVE_BONUS(5, true, 30000000),
    FIVE(5, false, 1500000),
    FOUR(4, false, 50000),
    THREE(3, false, 5000),
    ZERO(0, false, 0);

    private final int match;
    private final boolean isBonus;
    private final int prize;

    Rank(int match, boolean isBonus, int prize) {
        this.match = match;
        this.isBonus = isBonus;
        this.prize = prize;
    }

    public static Rank of(int matchCount, boolean bonusMatched) {
        if (matchCount == 6) {
            return SIX;
        }
        if (matchCount == 5 && bonusMatched) {
            return FIVE_BONUS;
        }
        if (matchCount == 5) {
            return FIVE;
        }
        if (matchCount == 4) {
            return FOUR;
        }
        if (matchCount == 3) {
            return THREE;
        }
        return ZERO;
    }

    public int prize() {
        return prize;
    }
}
