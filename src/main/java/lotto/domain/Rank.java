package lotto.domain;

public enum Rank {
    FIRST(6, false, 2_000_000_000),
    SECOND(5, true, 30_000_000),
    THIRD(5, false, 1_500_000),
    FOURTH(4, false, 50_000),
    FIFTH(3, false, 5_000),
    MISS(0, false, 0);

    private final int matchCount;
    private final boolean needsBonus;
    private final int prize;

    Rank(int matchCount, boolean needsBonus, int prize) {
        this.matchCount = matchCount;
        this.needsBonus = needsBonus;
        this.prize = prize;
    }

    public int matchCount() { return matchCount; }
    public int prize() { return prize; }
    public boolean needsBonus() { return needsBonus; }

    public static Rank of(long matchCount, boolean bonusMatched) {
        if (matchCount == 6) return FIRST;
        if (matchCount == 5 && bonusMatched) return SECOND;
        if (matchCount == 5) return THIRD;
        if (matchCount == 4) return FOURTH;
        if (matchCount == 3) return FIFTH;
        return MISS;
    }
}
