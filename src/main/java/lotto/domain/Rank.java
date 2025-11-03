package lotto.domain;

public enum Rank {
    FIRST(6, false, 2_000_000_000),
    SECOND(5, true, 30_000_000),
    THIRD(5, false, 1_500_000),
    FOURTH(4, false, 50_000),
    FIFTH(3, false, 5_000),
    NONE(0, false, 0);

    public final int matchCount;
    public final boolean needsBonus;
    public final int prize;

    Rank(int matchCount, boolean needsBonus, int prize) {
        this.matchCount = matchCount;
        this.needsBonus = needsBonus;
        this.prize = prize;
    }

    public static Rank of(int matches, boolean bonusMatch) {
        if (matches == 6) { return FIRST; }
        if (matches == 5 && bonusMatch) { return SECOND; }
        if (matches == 5) { return THIRD; }
        if (matches == 4) { return FOURTH; }
        if (matches == 3) { return FIFTH; }
        return NONE;
    }
}
