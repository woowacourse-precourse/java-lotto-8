package lotto.domain;

public enum Rank {

    FIRST(6, false, 2_000_000_000),
    SECOND(5, true, 30_000_000),
    THIRD(5, false, 1_500_000),
    FOURTH(4, false, 50_000),
    FIFTH(3, false, 5_000),
    NONE(0, false, 0); // 2개 이하 일치

    private final int matchCount;
    private final boolean needsBonus;
    private final int prizeMoney;

    Rank(int matchCount, boolean needsBonus, int prizeMoney) {
        this.matchCount = matchCount;
        this.needsBonus = needsBonus;
        this.prizeMoney = prizeMoney;
    }

    public static Rank valueOf(int matchCount, boolean hasBonus) {
        if (matchCount == FIRST.matchCount) {
            return FIRST;
        }
        if (matchCount == SECOND.matchCount && hasBonus) {
            return SECOND;
        }
        if (matchCount == THIRD.matchCount && !hasBonus) {
            return THIRD;
        }

        if (matchCount == FOURTH.matchCount) {
            return FOURTH;
        }
        if (matchCount == FIFTH.matchCount) {
            return FIFTH;
        }

        return NONE;
    }

    public int getPrizeMoney() {
        return prizeMoney;
    }

    public int getMatchCount() {
        return matchCount;
    }

    public boolean getNeedsBonus() {
        return needsBonus;
    }
}