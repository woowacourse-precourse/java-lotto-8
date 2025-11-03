package lotto.domain;

import java.util.Arrays;

public enum Rank {
    FIRST(6, false, 2_000_000_000, "6개 일치"),
    SECOND(5, true, 30_000_000, " 5개 일치, 보너스 볼 일치"),
    THIRD(5, false, 1_500_000, "5개 일치"),
    FOURTH(4, false, 50_000, "4개 일치"),
    FIFTH(3, false, 5_000, "3개 일치"),
    MISS(0, false, 0, "");

    private final int matchCount;
    private final boolean bonusMatch;
    private final int prize;
    private final String displayName;

    Rank(int matchCount, boolean bonusMatch, int prize, String displayName) {
        this.matchCount = matchCount;
        this.bonusMatch = bonusMatch;
        this.prize = prize;
        this.displayName = displayName;
    }

    public static Rank valueOf(int matchCount, boolean bonusMatch) {
        return Arrays.stream(values())
                .filter(rank -> rank.matchCount == matchCount && rank.bonusMatch == bonusMatch)
                .findFirst()
                .orElseGet(() -> Arrays.stream(values())
                        .filter(rank -> rank.matchCount == matchCount && !rank.bonusMatch)
                        .findFirst()
                        .orElse(MISS));
    }

    public int getPrize() {
        return prize;
    }

    public String getDisplayName() {
        return displayName;
    }
}
