package lotto.valid.domain;

import java.util.Arrays;

public enum Rank {
    FIRST(6, false, 2_000_000_000L, "6개 일치 (2,000,000,000원)"),
    SECOND(5, true, 30_000_000L, "5개 일치, 보너스 볼 일치 (30,000,000원)"),
    THIRD(5, false, 1_500_000L, "5개 일치 (1,500,000원)"),
    FOURTH(4, false, 50_000L, "4개 일치 (50,000원)"),
    FIFTH(3, false, 5_000L, "3개 일치 (5,000원)"),
    MISS(0, false, 0L, "");

    private final int matchCount;
    private final boolean requiresBonus;
    private final long prize;
    private final String description;

    Rank(int matchCount, boolean requiresBonus, long prize, String description) {
        this.matchCount = matchCount;
        this.requiresBonus = requiresBonus;
        this.prize = prize;
        this.description = description;
    }

    public long getPrize() {
        return prize;
    }

    public String getDescription() {
        return description;
    }

    public static Rank of(int matchCount, boolean bonusMatched) {
        return Arrays.stream(values())
                .filter(rank -> rank.isSame(matchCount, bonusMatched))
                .findFirst()
                .orElse(MISS);
    }

    private boolean isSame(int matchCount, boolean bonusMatched) {
        if (this == MISS) {
            return false;
        }
        if (this.matchCount != matchCount) {
            return false;
        }
        if (this.requiresBonus && !bonusMatched) {
            return false;
        }
        if (!this.requiresBonus && bonusMatched && this.matchCount == 5) {
            // 5개 + 보너스 맞추면 SECOND 이어야 함
            return false;
        }
        return true;
    }

    public boolean shouldDisplay() {
        return this != MISS;
    }
}
