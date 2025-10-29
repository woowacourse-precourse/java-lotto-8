package lotto.domain;

import java.util.EnumMap;
import java.util.Map;

public class Result {
    private final Map<Rank, Integer> counts;
    private final int totalPrize;

    public Result(Map<Rank, Integer> counts, int totalPrize) {
        Map<Rank, Integer> rankToInteger = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            int value = counts.getOrDefault(rank, 0);
            rankToInteger.put(rank, value);
        }

        this.counts = rankToInteger;
        this.totalPrize = totalPrize;
    }

    public Map<Rank, Integer> counts() {
        return counts;
    }

    public int totalPrize() {
        return totalPrize;
    }
}