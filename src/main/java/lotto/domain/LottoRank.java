package lotto.domain;

import java.util.Arrays;
import java.util.List;

public enum LottoRank {
    FIRST(6, false, 2_000_000_000, "6개 일치 (2,000,000,000원)"),
    SECOND(5, true, 30_000_000, "5개 일치, 보너스 볼 일치 (30,000,000원)"),
    THIRD(5, false, 1_500_000, "5개 일치 (1,500,000원)"),
    FOURTH(4, false, 50_000, "4개 일치 (50,000원)"),
    FIFTH(3, false, 5_000, "3개 일치 (5,000원)"),
    MISS(0, false, 0, "");

    private final int matchCount;
    private final boolean matchBonus;
    private final long prizeMoney;
    private final String message;

    LottoRank(int matchCount, boolean matchBonus, long prizeMoney, String message) {
        this.matchCount = matchCount;
        this.matchBonus = matchBonus;
        this.prizeMoney = prizeMoney;
        this.message = message;
    }

    public static LottoRank valueOf(int matchCount, boolean matchBonus) {
        // 3개 미만 일치는 MISS로 처리하여 로직 단순화
        if (matchCount < 3) {
            return MISS;
        }
        return findRank(matchCount, matchBonus);
    }

    // indent depth 1 유지
    private static LottoRank findRank(int matchCount, boolean matchBonus) {
        List<LottoRank> candidates = getMatchCandidates(matchCount);
        return candidates.stream()
                .filter(rank -> rank.matchBonus == matchBonus) // 2등과 3등을 구분
                .findFirst()
                .orElse(MISS); // 일치하는 Rank가 없으면 MISS
    }

    // indent depth 1 유지 (메서드 분리)
    private static List<LottoRank> getMatchCandidates(int matchCount) {
        return Arrays.stream(values())
                .filter(rank -> rank.matchCount == matchCount)
                .filter(rank -> !rank.isMiss())
                .toList();
    }

    // Getter 및 헬퍼 메서드 (15라인 제한 준수)
    public boolean isMiss() {
        return this.matchCount < 3;
    }

    public long getPrizeMoney() {
        return prizeMoney;
    }

    public String getMessage() {
        return message;
    }
}