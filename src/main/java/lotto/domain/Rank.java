package lotto.domain;

// 등수 정의 예시
public enum Rank {
    FIRST(6, false),           // 6개 일치
    SECOND(5, true),           // 5개 + 보너스
    THIRD(5, false),           // 5개
    FOURTH(4, false),          // 4개
    FIFTH(3, false),           // 3개
    MISS(0, false);            // 그 외

    private final int matchCount;
    private final boolean needsBonus;

    Rank(int matchCount, boolean needsBonus) {
        this.matchCount = matchCount;
        this.needsBonus = needsBonus;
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
