package lotto.domain;

public enum Rank {
    FIRST(6, false, 2_000_000_000L),
    SECOND(5, true,   30_000_000L),
    THIRD(5, false,    1_500_000L),
    FOURTH(4, false,       50_000L),
    FIFTH(3, false,        5_000L),
    NONE(0, false,              0L);

    private final int matchCount;
    private final boolean requiresBonus;
    private final long prize;

    Rank(final int matchCount, final boolean requiresBonus, final long prize) {
        this.matchCount = matchCount;
        this.requiresBonus = requiresBonus;
        this.prize = prize;
    }

    public long prize() {
        return prize;
    }

    public static Rank of(final int matches, final boolean bonusMatched) {
        for (Rank rank : values()) {
            if (rank.matchCount == matches) {
                if (rank.requiresBonus == bonusMatched || !rank.requiresBonus) {
                    return rank;
                }
            }
        }
        return NONE;
    }
}
