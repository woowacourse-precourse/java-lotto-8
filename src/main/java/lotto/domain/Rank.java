package lotto.domain;

import java.util.Arrays;
import java.util.Optional;

public enum Rank {
    FIFTH(5_000L, "3개 일치 (5,000원)", 3, false),
    FOURTH(50_000L, "4개 일치 (50,000원)", 4, false),
    THIRD(1_500_000L, "5개 일치 (1,500,000원)", 5, false),
    SECOND(30_000_000L, "5개 일치, 보너스 볼 일치 (30,000,000원)", 5, true),
    FIRST(2_000_000_000L, "6개 일치 (2,000,000,000원)", 6, false);

    private final long prize;
    private final String description;
    private final int matchCount;
    private final boolean hasBonusNumberMatch;

    Rank(long prize, String description, int matchCount, boolean hasBonusNumberMatch) {
        this.prize = prize;
        this.description = description;
        this.matchCount = matchCount;
        this.hasBonusNumberMatch = hasBonusNumberMatch;
    }

    public static Optional<Rank> findRank(int matchCount, boolean hasBonusNumberMatch) {
        return Arrays.stream(Rank.values())
                .filter(rank ->
                    rank.matchCount == matchCount &&
                    (matchCount != 5 || rank.hasBonusNumberMatch == hasBonusNumberMatch) // 5일떄는 보너스 넘버도 고려
                )
                .findAny();
    }

    public long getPrize() {
        return prize;
    }

    public String getDescription() {
        return description;
    }
}
