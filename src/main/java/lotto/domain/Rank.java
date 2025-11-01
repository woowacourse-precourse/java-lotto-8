package lotto.domain;

import java.util.Arrays;

public enum Rank {
    FIRST(2_000_000_000, 6, false),
    SECOND(30_000_000, 5, true),
    THIRD(1_500_000, 5, false),
    FOURTH(50_000, 4, false),
    FIFTH(5_000, 3, false),
    MISS(0, 0, false);

    private final int prize;
    private final int matchCount;
    private final boolean bonusMatched;

    Rank(int prize, int matchCount, boolean bonusMatched) {
        this.prize = prize;
        this.matchCount = matchCount;
        this.bonusMatched = bonusMatched;
    }

    public int getPrize() {
        return prize;
    }

    public static Rank findRank(int matchCount, boolean bonusMatched) {
        return Arrays.stream(values()).filter(rank -> {
            if (matchCount == 5) {
                return rank.matchCount == matchCount && rank.bonusMatched == bonusMatched;
            }
            return rank.matchCount == matchCount;
        }).findFirst().orElse(MISS);
    }

}
