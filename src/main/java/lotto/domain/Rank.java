package lotto.domain;

public enum Rank {
    FIRST(6, false, 2_000_000_000),    // 6개 일치 → 20억
    SECOND(5, true, 30_000_000),       // 5개 + 보너스 → 3천만 원
    THIRD(5, false, 1_500_000),        // 5개 일치 → 150만 원
    FOURTH(4, false, 50_000),          // 4개 일치 → 5만 원
    FIFTH(3, false, 5_000),            // 3개 일치 → 5천 원
    MISS(0, false, 0);                 // 그 외 → 낙첨

    private final int matchCount;
    private final boolean needsBonus;
    private final int prizeMoney;

    Rank(int matchCount, boolean needsBonus, int prizeMoney) {
        this.matchCount = matchCount;
        this.needsBonus = needsBonus;
        this.prizeMoney = prizeMoney;
    }

    public int getPrizeMoney() {
        return prizeMoney;
    }

    public static Rank of(int matchCount, boolean bonusMatch) {
        if (matchCount == 6) return FIRST;
        if (matchCount == 5 && bonusMatch) return SECOND;
        if (matchCount == 5) return THIRD;
        if (matchCount == 4) return FOURTH;
        if (matchCount == 3) return FIFTH;
        return MISS;
    }
}