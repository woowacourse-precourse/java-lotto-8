package lotto.domain;

import java.util.EnumMap;
import java.util.Map;

public class LottoResult {
    private final Map<Rank, Integer> results = new EnumMap<>(Rank.class);

    public void addResult(Rank rank) {
        results.put(rank, results.getOrDefault(rank, 0) + 1);
    }

    public Map<Rank, Integer> getResults() {
        return results;
    }

    public double getYield(int amount) {
        long total = results.entrySet().stream()
            .mapToLong(e -> (long) e.getKey().getReward() * e.getValue())
            .sum();
        return (double) total / amount * 100;
    }
}

