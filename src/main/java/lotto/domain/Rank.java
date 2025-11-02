package lotto.domain;

import java.util.Arrays;

public enum Rank {
    FIRST(6, false, 2_000_000_000L, "6개 일치 (2,000,000,000원)"),
    SECOND(5, true, 30_000_000L, "5개 일치, 보너스 볼 일치 (30,000,000원)"),
    THIRD(5, false, 1_500_000L, "5개 일치 (1,500,000원)"),
    FOURTH(4, false, 50_000L, "4개 일치 (50,000원)"),
    FIFTH(3, false, 5_000L, "3개 일치 (5,000원)"),
    MISS(0, false, 0L, "불일치");

    private final int matchCount;
    private final boolean bonusMatch;
    private final long winningAmount;
    private final String description;

    Rank(int matchCount, boolean bonusMatch, long winningAmount, String description) {
        this.matchCount = matchCount;
        this.bonusMatch = bonusMatch;
        this.winningAmount = winningAmount;
        this.description = description;
    }

    public static Rank findByMatch(int matchCount, boolean bonusMatch) {
        if (matchCount < 3) {
            return MISS;
        }
        if (matchCount == 5) {
            if (bonusMatch) {
                return SECOND;
            }
            return THIRD;
        }
        return Arrays.stream(values())
                .filter(rank -> rank.matchCount == matchCount && !rank.bonusMatch)
                .filter(rank -> rank != SECOND && rank != THIRD)
                .findFirst()
                .orElse(MISS);
    }

    public long getWinningAmount() {
        return winningAmount;
    }

    public String getDescription() {
        return description;
    }
}
