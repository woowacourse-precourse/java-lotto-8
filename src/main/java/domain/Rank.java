package domain;

public enum Rank {
    SIX(6, false, 2_000_000_000),
    FIVE_BONUS(5, true, 30_000_000),
    FIVE(5, false, 1_500_000),
    FOUR(4, false, 50_000),
    THREE(3, false, 5_000),
    MISS(0, false, 0);

    public final int match;
    public final boolean bonus;
    public final int prize;

    Rank(int match, boolean bonus, int prize) {
        this.match = match;
        this.bonus = bonus;
        this.prize = prize;
    }

    public static Rank from(int match, boolean bonusMatched) {
        if (match == 6) return SIX;
        if (match == 5 && bonusMatched) return FIVE_BONUS;
        if (match == 5) return FIVE;
        if (match == 4) return FOUR;
        if (match == 3) return THREE;
        return MISS;
    }
}
