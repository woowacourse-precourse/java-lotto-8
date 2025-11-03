package lotto.model;

import java.util.Arrays;

public enum Rank {
    FIRST(6, false, 2_000_000_000L),
    SECOND(5, true, 30_000_000L),
    THIRD(5, false, 1_500_000L),
    FOURTH(4, false, 50_000L),
    FIFTH(3, false, 5_000L),
    MISS(0, false, 0L);

    private final int matchCount;
    private final boolean matchBonus;
    private final long prize;

    Rank(int matchCount, boolean matchBonus, long prize) {
        this.matchCount = matchCount;
        this.matchBonus = matchBonus;
        this.prize = prize;
    }

    public long prize() {
        return prize;
    }

    public static Rank of(int matchCount, boolean bonusMatched) {
        return Arrays.stream(values())
                .filter(rank -> rank.matches(matchCount, bonusMatched))
                .findFirst()
                .orElse(MISS);
    }

    private boolean matches(int count, boolean bonus) {
        return this.matchCount == count && this.matchBonus == bonus;
    }
}
