package lotto;

import java.util.Arrays;

public enum Rank {
    FIRST(6, false, 2_000_000_000L),
    SECOND(5, true, 30_000_000L),
    THIRD(5, false, 1_500_000L),
    FOURTH(4, false, 50_000L),
    FIFTH(3, false, 5_000L),
    NONE(0, false, 0L);

    private final int matchCount;
    private final boolean needsBonus;
    private final long prizeMoney;

    Rank(int matchCount, boolean needsBonus, long prizeMoney) {
        this.matchCount = matchCount;
        this.needsBonus = needsBonus;
        this.prizeMoney = prizeMoney;
    }

    public int getMatchCount() {
        return matchCount;
    }

    public boolean isBonusRequired() {
        return needsBonus;
    }

    public long getPrizeMoney() {
        return prizeMoney;
    }

    public static Rank valueOf(int matchCount, boolean hasBonus) {
        if (matchCount == 5) {
            return hasBonus ? SECOND : THIRD;
        }

        return Arrays.stream(values())
                .filter(rank -> rank.matchCount == matchCount && !rank.needsBonus)
                .findFirst()
                .orElse(NONE);
    }
}