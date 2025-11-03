package lotto;

public enum Rank {
    SIX(6, false, 2_000_000_000),
    FIVE_BONUS(5, true, 30_000_000),
    FIVE(5, false, 1_500_000),
    FOUR(4, false, 50_000),
    THREE(3, false, 5_000),
    MISS(0, false, 0);

    private final int matchCount;
    private final boolean bonus;
    private final int prize;

    Rank(int matchCount, boolean bonus, int prize) {
        this.matchCount = matchCount;
        this.bonus = bonus;
        this.prize = prize;
    }

    public int getPrize() { return prize; }

    public static Rank of(int matchCount, boolean bonusMatch) {
        if (matchCount == 6) return SIX;
        if (matchCount == 5 && bonusMatch) return FIVE_BONUS;
        if (matchCount == 5) return FIVE;
        if (matchCount == 4) return FOUR;
        if (matchCount == 3) return THREE;
        return MISS;
    }
}

