package lotto.domain;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

public class Result {
    private final Map<Rank, Integer> stats = new EnumMap<>(Rank.class);

    public Result() {
        for (Rank rank : Rank.values()) {
            stats.put(rank, 0);
        }
    }

    public void add(Rank rank) {
        stats.put(rank, stats.get(rank) + 1);
    }

    public int getCount(Rank rank) {
        return stats.get(rank);
    }

    public Map<Rank, Integer> getStats() {
        return Collections.unmodifiableMap(stats);
    }

    public int getTotalPrize() {
        return stats.entrySet().stream()
                .mapToInt(entry -> entry.getKey().getPrize() * entry.getValue())
                .sum();
    }
}