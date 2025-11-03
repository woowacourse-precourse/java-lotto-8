package lotto.domain;

public enum LottoRank {

    FIRST(6, false, 2_000_000_000L),
    SECOND(5, true, 30_000_000L),
    THIRD(5, false, 1_500_000L),
    FOURTH(4, false, 50_000L),
    FIFTH(3, false, 5_000L),
    MISS(0, false, 0L);

    private final int matchCount;
    private final boolean needsBonus;
    private final long prizeMoney;

    LottoRank(int matchCount, boolean needsBonus, long prizeMoney) {
        this.matchCount = matchCount;
        this.needsBonus = needsBonus;
        this.prizeMoney = prizeMoney;
    }

    public static LottoRank of(int matchCount, boolean hasBonus) {
        if (matchCount == 6) return FIRST;
        if (matchCount == 5 && hasBonus) return SECOND;
        if (matchCount == 5) return THIRD;
        if (matchCount == 4) return FOURTH;
        if (matchCount == 3) return FIFTH;
        return MISS;
    }

    public long getPrizeMoney() {
        return prizeMoney;
    }

    public int getMatchCount() {
        return matchCount;
    }

    public boolean getNeedsBonus() {
        return needsBonus;
    }
}