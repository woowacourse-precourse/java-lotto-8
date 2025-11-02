package lotto.domain;

public enum Rank {
    FIRST(6, false, 2_000_000_000),
    SECOND(5, true, 30_000_000),
    THIRD(5, false, 1_500_000),
    FOURTH(4, false, 50_000),
    FIFTH(3, false, 5_000),
    NONE(0, false, 0);

    private final int matchCount;
    private final boolean bonusRequired;
    private final int prize;

    Rank(int matchCount, boolean bonusRequired, int prize) {
        this.matchCount = matchCount;
        this.bonusRequired = bonusRequired;
        this.prize = prize;
    }

    public int prize() {
        return prize;
    }

    public static Rank of(int match, boolean bonusHit) {
        if (match == 6)
            return FIRST;
        if (match == 5 && bonusHit)
            return SECOND;
        if (match == 5)
            return THIRD;
        if (match == 4)
            return FOURTH;
        if (match == 3)
            return FIFTH;
        return NONE;
    }
}