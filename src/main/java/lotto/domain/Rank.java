package lotto.domain;

import java.util.Arrays;
import java.util.Comparator;

public enum Rank {
    FIRST(6, 2_000_000_000L),
    SECOND(5, 30_000_000L),
    THIRD(5, 1_500_000L),
    FOURTH(4, 50_000L),
    FIFTH(3, 5_000L),
    MISS(0, 0L);

    private final int matchCount;
    private final long prizeMoney;

    Rank(int matchCount, long prizeMoney) {
        this.matchCount = matchCount;
        this.prizeMoney = prizeMoney;
    }

    public long getPrizeMoney() {
        return prizeMoney;
    }

    public int getMatchCount() {
        return matchCount;
    }

    /**
     * 일치하는 숫자 개수와 보너스 볼 일치 여부로 당첨 등수를 반환합니다.
     * @param matchCount 일치하는 숫자 개수
     * @param matchBonus 보너스 볼 일치 여부
     * @return 당첨 등수 (Rank)
     */
    public static Rank valueOf(long matchCount, boolean matchBonus) {
        if (matchCount == FIRST.matchCount) {
            return FIRST;
        }
        if (matchCount == SECOND.matchCount && matchBonus) {
            return SECOND;
        }
        if (matchCount == THIRD.matchCount) {
            return THIRD;
        }
        if (matchCount == FOURTH.matchCount) {
            return FOURTH;
        }
        if (matchCount == FIFTH.matchCount) {
            return FIFTH;
        }
        return MISS;
    }

    public static Rank[] getRanksForView() {
        return Arrays.stream(values())
                .filter(rank -> rank != MISS)
                .sorted(Comparator.comparingLong(r -> r.prizeMoney))
                .toArray(Rank[]::new);
    }
}
