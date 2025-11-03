package lotto.domain;

import java.util.Arrays;

public enum Rank {
    FIRST(6, 2_000_000_000, false, "6개 일치"),
    SECOND(5, 30_000_000, true, "5개 일치, 보너스 볼 일치"),
    THIRD(5, 1_500_000, false, "5개 일치"),
    FOURTH(4, 50_000, false, "4개 일치"),
    FIFTH(3, 5_000, false, "3개 일치"),
    MISS(0, 0, false, "낙첨");

    private final int matchCount;
    private final int prize;
    private final boolean needsBonus;
    private final String description;

    Rank(int matchCount, int prize, boolean needsBonus, String description) {
        this.matchCount = matchCount;
        this.prize = prize;
        this.needsBonus = needsBonus;
        this.description = description;
    }

    public static Rank valueOf(long matchCount, boolean matchBonus) {
        if (matchCount == 6) {
            return FIRST;
        }
        if (matchCount == 5 && matchBonus) {
            return SECOND;
        }
        if (matchCount == 5) {
            return THIRD;
        }
        return Arrays.stream(values())
                .filter(rank -> rank.matchCount == matchCount && !rank.needsBonus)
                .findFirst()
                .orElse(MISS);
    }

    public int getPrize() {
        return prize;
    }

    public String getDescription() {
        return description;
    }
}