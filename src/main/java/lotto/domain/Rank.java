package lotto.domain;

import java.util.Arrays;

public enum Rank {
    FIRST(6, false, 2_000_000_000),
    SECOND(5, true, 30_000_000),
    THIRD(5, false, 1_500_000),
    FOURTH(4, false, 50_000),
    FIFTH(3, false, 5_000),
    MISS(0, false, 0);


    private final int matchedCount;
    private final boolean bonusMatched;
    private final int reward;

    Rank(int matchedCount, boolean bonusMatched, int reward) {
        this.matchedCount = matchedCount;
        this.bonusMatched = bonusMatched;
        this.reward = reward;
    }

    public int getMatchedCount() {
        return matchedCount;
    }

    public int getReward() {
        return reward;
    }

    public static Rank from(int matchedCount, boolean bonusMatched) {
        return Arrays.stream(values())
                .filter(rank -> rank.matchedCount == matchedCount)
                .filter(rank -> matchedCount != 5 || rank.bonusMatched == bonusMatched)
                .findFirst()
                .orElse(MISS);
    }

    public boolean isWinning() {
        return this != MISS;
    }
}
