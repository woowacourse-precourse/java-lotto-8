package lotto.domain;

import java.util.Arrays;

public enum Rank {
    FIRST(2_000_000_000L, 6, false),
    SECOND(30_000_000L, 5, true),
    THIRD(1_500_000L, 5, false),
    FOURTH(50_000L, 4, false),
    FIFTH(5_000L, 3, false),
    MISS(0L, 0, false);

    private final long prize;
    private final int matchCount;
    private final boolean bonusMatched;

    Rank(long prize, int matchCount, boolean bonusMatched) {
        this.prize = prize;
        this.matchCount = matchCount;
        this.bonusMatched = bonusMatched;
    }

    public long getPrize() {
        return prize;
    }

    public static Rank findRank(int matchCount, boolean bonusMatched) {
        return Arrays.stream(values())
                .filter(rank -> isMatchingRank(matchCount, bonusMatched, rank))
                .findFirst()
                .orElse(MISS);
    }

    private static boolean isMatchingRank(int matchCount, boolean bonusMatched, Rank rank) {
        if (matchCount == 5) {
            return rank.matchCount == matchCount
                    && rank.bonusMatched == bonusMatched;
        }
        return rank.matchCount == matchCount;
    }

}
