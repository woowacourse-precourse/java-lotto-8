package lotto.domain;

import java.util.Arrays;

public enum Rank {
    MISS(0, 0, false),
    FIFTH(3, 5000, false),
    FOURTH(4, 50000, false),
    THIRD(5, 1500000, false),
    SECOND(5, 30000000, true),
    FIRST(6, 2000000000, false);

    private final int matchCount;
    private final int prizeMoney;
    private final boolean bonusRequired;

    Rank(int matchCount, int prizeMoney, boolean bonusRequired) {
        this.matchCount = matchCount;
        this.prizeMoney = prizeMoney;
        this.bonusRequired = bonusRequired;
    }

    public static Rank from(int matchCount, boolean bonusMatch) {
        if (matchCount == 5 && bonusMatch) {
            return SECOND;
        }

        return Arrays.stream(Rank.values())
                .filter(rank -> rank.matchCount == matchCount && !rank.bonusRequired)
                .findFirst()
                .orElse(MISS);
    }

    public int getMatchCount() {
        return this.matchCount;
    }

    public int getPrizeMoney() {
        return this.prizeMoney;
    }

    public boolean isBonusRequired() {
        return this.bonusRequired;
    }

    public String getKey() {
        return this.name();
    }

}
