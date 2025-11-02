package lotto.domain;

import java.util.Arrays;

public enum Rank {
    // 1등: 6개 번호 일치 / 2,000,000,000원
    FIRST(6, 2_000_000_000, false),

    // 2등: 5개 번호 + 보너스 번호 일치 / 30,000,000원
    SECOND(5, 30_000_000, true),

    // 3등: 5개 번호 일치 / 1,500,000원
    THIRD(5, 1_500_000, false),

    // 4등: 4개 번호 일치 / 50,000원
    FOURTH(4, 50_000, false),

    // 5등: 3개 번호 일치 / 5,000원
    FIFTH(3, 5_000, false),

    // 꽝
    MISS(0, 0, false);

    private final int matchCount;
    private final int prize;
    private final boolean bonusRequired;

    Rank(int matchCount, int prize, boolean bonusRequired) {
        this.matchCount = matchCount;
        this.prize = prize;
        this.bonusRequired = bonusRequired;
    }

    public int getPrize() {
        return prize;
    }

    public int getMatchCount() {
        return matchCount;
    }

    /**
     * 일치 개수와 보너스 여부로 당첨 등수를 반환합니다.
     */
    public static Rank valueOf(int matchCount, boolean bonusMatch) {
        // 2등(SECOND) 또는 3등(THIRD) 처리
        if (matchCount == 5) {
            if (bonusMatch) {
                return SECOND;
            }
            return THIRD;
        }

        // 1등, 4등, 5등, 꽝(MISS) 처리
        return Arrays.stream(values())
                .filter(rank -> !rank.bonusRequired) // 2등, 3등 케이스는 위에서 처리
                .filter(rank -> rank.matchCount == matchCount)
                .findFirst()
                .orElse(MISS);
    }
}