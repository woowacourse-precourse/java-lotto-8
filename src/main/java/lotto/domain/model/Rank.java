package lotto.domain.model;

public enum Rank {
    FIRST (2_000_000_000L, true),
    SECOND(   30_000_000L, true),
    THIRD (    1_500_000L, true),
    FOURTH(       50_000L, true),
    FIFTH (        5_000L, true),
    MISS  (             0L, false);

    private final long prize;
    private final boolean winning;

    Rank(long prize, boolean winning) {
        this.prize = prize;
        this.winning = winning;
    }

    public long prize() {
        return prize;
    }

    public boolean isWinning() {
        return winning;
    }

    public static Rank from(int matchCount, boolean bonusMatch) {
        if (matchCount == 6) return FIRST;
        if (matchCount == 5 && bonusMatch) return SECOND;
        if (matchCount == 5) return THIRD;
        if (matchCount == 4) return FOURTH;
        if (matchCount == 3) return FIFTH;
        return MISS;
    }
}
