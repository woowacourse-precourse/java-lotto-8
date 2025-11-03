package lotto.domain;

public enum Rank {
    // 1등: 6개 일치 / 2,000,000,000원
    FIRST(6, false, 2_000_000_000L),

    // 2등: 5개 번호 + 보너스 번호 일치 / 30,000,000원
    SECOND(5, true, 30_000_000L),

    // 3등: 5개 번호 일치 / 1,500,000원
    THIRD(5, false, 1_500_000L),

    // 4등: 4개 번호 일치 / 50,000원
    FOURTH(4, false, 50_000L),

    // 5등: 3개 번호 일치 / 5,000원
    FIFTH(3, false, 5_000L),

    // 꽝
    MISS(0, false, 0L);

    private final int matchCount;
    private final boolean requiresBonus; // 2등(SECOND)만 true
    private final long prizeMoney;

    Rank(int matchCount, boolean requiresBonus, long prizeMoney) {
        this.matchCount = matchCount;
        this.requiresBonus = requiresBonus;
        this.prizeMoney = prizeMoney;
    }

    public static Rank valueOf(int matchCount, boolean bonusMatch) {
        if (matchCount == 6) {
            return FIRST;
        }
        
        if (matchCount == 5 && bonusMatch) {
            return SECOND;
        }

        if (matchCount == 5) {
            return THIRD;
        }

        if (matchCount == 4) {
            return FOURTH;
        }

        if (matchCount == 3) {
            return FIFTH;
        }

        return MISS;
    }

    public int getMatchCount() {
        return matchCount;
    }

    public long getPrizeMoney() {
        return prizeMoney;
    }
}