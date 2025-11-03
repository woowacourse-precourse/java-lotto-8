package lotto.service;

import lotto.domain.Rank;

import java.util.EnumMap;
import java.util.Map;

public class Result {
    private final Map<Rank, Integer> counts = new EnumMap<>(Rank.class);
    private int totalPrize = 0;

    public void add(Rank rank) {
        counts.put(rank, counts.getOrDefault(rank, 0) + 1);
        totalPrize += rank.prize();
    }

    public Map<Rank, Integer> counts() {
        return counts;
    }

    public int totalPrize() {
        return totalPrize;
    }
}
