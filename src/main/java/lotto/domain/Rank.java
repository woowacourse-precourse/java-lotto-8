package lotto.domain;

import java.util.List;

public enum Rank {
    FIRST(6, 2_000_000_000L, false),
    SECOND(5, 30_000_000L, true),
    THIRD(5, 1_500_000L, false),
    FOURTH(4, 50_000L, false),
    FIFTH(3, 5_000L, false),
    MISS(0, 0L, false);

    private static final int MATCH_FIVE = 5;
    private static final List<Rank> DISPLAY_RANKS = List.of(
            FIFTH, FOURTH, THIRD, SECOND, FIRST
    );
    private final int matchCount;
    private final long prizeMoney;
    private final boolean matchBonus;

    Rank(int matchCount, long prizeMoney, boolean matchBonus) {
        this.matchCount = matchCount;
        this.prizeMoney = prizeMoney;
        this.matchBonus = matchBonus;
    }

    public static Rank valueOf(int matchCount, boolean matchBonus) {
        if (matchBonus && matchCount == MATCH_FIVE) {
            return SECOND;
        }

        if (matchCount == MATCH_FIVE) {
            return THIRD;
        }

        for (Rank rank : values()) {
            if (rank.matchCount == matchCount && !rank.matchBonus) {
                return rank;
            }
        }

        return MISS;
    }

    public static List<Rank> getDisplayRanks() {
        return DISPLAY_RANKS;
    }

    public int getMatchCount() {
        return matchCount;
    }

    public long getPrizeMoney() {
        return prizeMoney;
    }
}
