package lotto.domain;

import java.util.Arrays;
import java.util.Map;

public enum LottoRank {

    FIRST(6, 2000000000),
    SECOND(5, 30000000),
    THIRD(5, 1500000),
    FOURTH(4, 50000),
    FIFTH(3, 5000),
    MISS(0, 0),
    ;

    private final int matchCount;
    private final int prizeMoney;

    LottoRank(int matchCount, int prizeMoney) {
        this.matchCount = matchCount;
        this.prizeMoney = prizeMoney;
    }

    public static LottoRank checkRank(int matchCount, boolean hasBonus) {
        if (matchCount == 5 && hasBonus) {
            return SECOND;
        }
        return Arrays.stream(values())
                .filter(rank -> rank.matchCount == matchCount)
                .filter(rank -> rank != SECOND)
                .findFirst()
                .orElse(MISS);
    }

    public static long calculateTotalPrize(Map<LottoRank, Integer> results) {
        long totalPrize = 0L;
        for (Map.Entry<LottoRank, Integer> entry : results.entrySet()) {
            LottoRank rank = entry.getKey();
            int count = entry.getValue();
            totalPrize += (long) rank.getPrizeMoney() * count;
        }
        return totalPrize;
    }

    public int getPrizeMoney() {
        return prizeMoney;
    }
}
