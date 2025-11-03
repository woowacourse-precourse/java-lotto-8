package lotto.domain;

import java.util.Arrays;

public enum Rank {

    FIRST(6, 2_000_000_000L),  // 1등
    SECOND(5, 30_000_000L, true), // 2등 (보너스 필요)
    THIRD(5, 1_500_000L),   // 3등 (보너스 불필요)
    FOURTH(4, 50_000L),    // 4등
    FIFTH(3, 5_000L),     // 5등
    MISS(0, 0L);          // 낙첨

    private final int matchCount;
    private final long prizeMoney;
    private final boolean needsBonus; // 2등 구분

    Rank(int matchCount, long prizeMoney) {
        this(matchCount, prizeMoney, false); // 기본값: 보너스 불필요
    }

    Rank(int matchCount, long prizeMoney, boolean needsBonus) {
        this.matchCount = matchCount;
        this.prizeMoney = prizeMoney;
        this.needsBonus = needsBonus;
    }


    /**
     * (TDD) 일치 개수와 보너스 여부로 적절한 Rank를 찾아 반환
     */
    public static Rank valueOf(int matchCount, boolean hasBonus) {
        if (matchCount == 5) { return findRankFor5Matches(hasBonus); }

        // needsBonus가 false인 랭크 중에서만 찾음
        return Arrays.stream(values())
                .filter(rank -> rank.matchCount == matchCount && !rank.needsBonus)
                .findFirst()
                .orElse(MISS);
    }

    private static Rank findRankFor5Matches(boolean hasBonus) {
        if (hasBonus) { return SECOND; }
        return THIRD;
    }

    public long getPrizeMoney() { return prizeMoney; }

    public int getMatchCount() { return matchCount; }
}
