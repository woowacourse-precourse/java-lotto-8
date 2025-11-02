package lotto.domain;

public enum Rank {
    FIRST(6, false, 2_000_000_000),
    SECOND(5, true, 30_000_000),
    THIRD(5, false, 1_500_000),
    FOURTH(4, false, 50_000),
    FIFTH(3, false, 5_000),
    NONE(0, false, 0);

    private final int matchCount;
    private final boolean requireBonus;
    private final long prize;

    Rank(int matchCount, boolean requireBonus, long prize) {
        this.matchCount = matchCount;
        this.requireBonus = requireBonus;
        this.prize = prize;
    }

    public static Rank of(int matchCount, boolean hasBonus) {
        if (matchCount == FIRST.matchCount) {
            return FIRST;
        }
        if (matchCount == SECOND.matchCount) {
            if (hasBonus) {
                return SECOND;
            }
            return THIRD;
        }
        if (matchCount == FOURTH.matchCount) {
            return FOURTH;
        }
        if (matchCount == FIFTH.matchCount) {
            return FIFTH;
        }
        return NONE;
    }

    public int matchCount() {
        return matchCount;
    }

    public boolean requireBonus() {
        return requireBonus;
    }

    public long prize() {
        return prize;
    }
}
