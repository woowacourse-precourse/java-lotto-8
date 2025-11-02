package lotto.domain;

import java.util.Arrays;

public enum Rank {
    MISS(0, 0L, "꽝"),
    FIRST(6, 2_000_000_000L, "6개 일치"),
    SECOND(5, 30_000_000L, "5개 일치, 보너스 볼 일치"),
    THIRD(5, 1_500_000L, "5개 일치"),
    FOURTH(4, 50_000L, "4개 일치"),
    FIFTH(3, 5_000L, "3개 일치");

    private static final int FIRST_MATCH_COUNT = 6;
    private static final int SECOND_MATCH_COUNT = 5;
    private static final int THIRD_MATCH_COUNT = 5;
    private static final int FOURTH_MATCH_COUNT = 4;
    private static final int FIFTH_MATCH_COUNT = 3;

    private final int matchCount;
    private final long prizeMoney;
    private final String description;

    Rank(int matchCount, long prizeMoney, String description) {
        this.matchCount = matchCount;
        this.prizeMoney = prizeMoney;
        this.description = description;
    }

    public static Rank valueOf(int matchCount, boolean matchBonus) {
        if(matchCount == SECOND.matchCount) {
            return determineSecondOrThird(matchBonus);
        }

        return Arrays.stream(Rank.values())
                .filter(rank -> rank != SECOND && rank != THIRD)
                .filter(rank -> rank.matchCount == matchCount)
                .findFirst()
                .orElse(MISS);
    }

    public long getPrizeMoney() {
        return prizeMoney;
    }

    public String getDescription() {
        return description;
    }

    private static Rank determineSecondOrThird(boolean matchBonus) {
        if(matchBonus) {
            return SECOND;
        }

        return THIRD;
    }
}
