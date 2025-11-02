package lotto.domain;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

public class WinningStatistics {
    private final Map<Rank, Integer> statistics;

    public WinningStatistics(Map<Rank, Integer> statistics) {
        this.statistics = new EnumMap<>(statistics);
    }

    public static WinningStatistics from(Map<Rank, Integer> statistics) {
        return new WinningStatistics(statistics);
    }

    public int getTotalPrize() {
        return statistics.entrySet().stream()
                .mapToInt(entry -> entry.getKey().getPrize() * entry.getValue())
                .sum();
    }

    public int getCount(Rank rank) {
        return statistics.getOrDefault(rank, 0);
    }

    public Map<Rank, Integer> getStatistics() {
        return Collections.unmodifiableMap(statistics);
    }
}
