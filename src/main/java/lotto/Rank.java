package lotto;

import java.util.Arrays;

public enum Rank {
    FIFTH(3, 5_000L, "3개 일치"),
    FOURTH(4, 50_000L, "4개 일치"),
    THIRD(5, 1_500_000L, "5개 일치"),
    SECOND(5, 30_000_000L, "5개 일치, 보너스 볼 일치", true),
    FIRST(6, 2_000_000_000L, "6개 일치"),
    NONE(0, 0L, "낙첨");

    private final int matchCount;
    private final long prize;
    private final String description;
    private final boolean needsBonus;

    Rank(int matchCount, long prize, String description) {
        this(matchCount, prize, description, false);
    }

    Rank(int matchCount, long prize, String description, boolean needsBonus) {
        this.matchCount = matchCount;
        this.prize = prize;
        this.description = description;
        this.needsBonus = needsBonus;
    }

    static Rank valueOf(int matchCount, boolean hasBonus) {
        if (matchCount == 5) {
            return hasBonus ? SECOND : THIRD;
        }

        return Arrays.stream(values())
                .filter(rank -> rank.matchCount == matchCount)
                .filter(rank -> rank != SECOND && rank != THIRD) // 2,3등은 위에서 걸렀음
                .findFirst()
                .orElse(NONE);
    }

    public long getPrize() {
        return prize;
    }

    public String getDescription() {
        return description;
    }
}
