package lotto.domain;

import java.util.Arrays;

public enum Rank {
    FIRST(6, "6개 일치", 2_000_000_000),
    SECOND(5, "5개 일치, 보너스 볼 일치", 30_000_000),
    THIRD(5, "5개 일치", 1_5000_000),
    FOURTH(4, "4개 일치", 50_000),
    FIFTH(3, "3개 일치", 5_000),
    MISS(0, "", 0);

    private final int matchCount;
    private final String description;
    private final int prizeMoney;

    Rank(int matchCount, String description, int prizeMoney) {
        this.matchCount = matchCount;
        this.description = description;
        this.prizeMoney = prizeMoney;
    }

    public static Rank valueOf(int matchCount, boolean matchBonus) {
        if (matchCount == 5 && !matchBonus) {
            return THIRD;
        }

        return Arrays.stream(values())
                .filter(rank -> rank.matchCount == matchCount)
                .findFirst()
                .orElse(MISS);
    }

    public String getDescription() {
        return description;
    }

    public int getPrizeMoney() {
        return prizeMoney;
    }
}
