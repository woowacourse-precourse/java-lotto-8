package lotto.domain;

import java.util.Arrays;
import java.util.Comparator;

public enum LottoResult {
    FIRST(6, false, 2_000_000_000, "6개 일치 (2,000,000,000원)"),
    SECOND(5, true, 30_000_000, "5개 일치, 보너스 볼 일치 (30,000,000원)"),
    THIRD(5, false, 1_500_000, "5개 일치 (1,500,000원)"),
    FOURTH(4, false, 50_000, "4개 일치 (50,000원)"),
    FIFTH(3, false, 5_000, "3개 일치 (5,000원)"),
    NONE(0, false, 0, "꽝");

    private final int matchCount;
    private final boolean matchBonus;
    private final long prizeMoney;
    private final String description;

    LottoResult(int matchCount, boolean matchBonus, long prizeMoney, String description) {
        this.matchCount = matchCount;
        this.matchBonus = matchBonus;
        this.prizeMoney = prizeMoney;
        this.description = description;
    }

    public static LottoResult valueOf(int matchCount, boolean matchBonus) {
        if (matchCount < 3) {
            return NONE;
        }

        return Arrays.stream(LottoResult.values())
            .filter(result -> result.matchCount == matchCount)
            .filter(result -> result.matchBonus == matchBonus)
            .filter(result -> result != NONE)
            .findFirst()
            .orElse(NONE);
    }

    public int getMatchCount() {
        return matchCount;
    }

    public boolean isMatchBonus() {
        return matchBonus;
    }

    public long getPrizeMoney() {
        return prizeMoney;
    }

    public String getDescription() {
        return description;
    }

    public static LottoResult[] getRankedResults() {
        return Arrays.stream(LottoResult.values())
            .filter(result -> result != NONE)
            .sorted(Comparator.comparingLong(LottoResult::getPrizeMoney))
            .toArray(LottoResult[]::new);
    }
}
