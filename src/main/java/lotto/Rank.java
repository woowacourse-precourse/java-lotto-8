package lotto;

import java.util.Arrays;

public enum Rank {
    // 순서: 일치 개수, 보너스 일치 여부, 당첨 금액 (long 사용)
    FIRST(6, false, 2_000_000_000L),    // 1등: 6개 일치
    SECOND(5, true, 30_000_000L),      // 2등: 5개 + 보너스 일치
    THIRD(5, false, 1_500_000L),       // 3등: 5개 일치
    FOURTH(4, false, 50_000L),         // 4등: 4개 일치
    FIFTH(3, false, 5_000L),           // 5등: 3개 일치
    NONE(0, false, 0L);                 // 꽝 (2개 이하 일치)

    private final int matchCount;
    private final boolean matchBonus;
    private final long prizeMoney;

    Rank(int matchCount, boolean matchBonus, long prizeMoney) {
        this.matchCount = matchCount;
        this.matchBonus = matchBonus;
        this.prizeMoney = prizeMoney;
    }

    /**
     * 일치 개수와 보너스 볼 일치 여부를 받아 해당하는 Rank를 반환합니다.
     */
    public static Rank valueOf(int matchCount, boolean isBonusMatched) {
        // 2개 이하 일치는 무조건 NONE 반환 (else 금지 제약 준수)
        if (matchCount < 3) {
            return NONE;
        }

        // 3개 이상 일치 시, Enum을 순회하며 일치하는 Rank를 찾습니다.
        return Arrays.stream(Rank.values())
                .filter(rank -> rank.matchCount == matchCount)
                .filter(rank -> rank.matchBonus == isBonusMatched)
                .filter(rank -> rank != NONE)
                .findFirst()
                .orElse(NONE);
    }

    // Getters
    public int getMatchCount() {
        return matchCount;
    }

    public long getPrizeMoney() {
        return prizeMoney;
    }

    public boolean isMatchBonus() {
        return matchBonus;
    }
}