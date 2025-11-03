package lotto.domain;

import java.util.EnumMap;
import java.util.Map;

public class RankStatistics {

    private static final int PERCENTAGE_MULTIPLIER = 100;

    private final Map<Rank, Integer> statistics;

    public RankStatistics() {
        this.statistics = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            statistics.put(rank, 0);
        }
    }

    public void add(Rank rank) {
        statistics.put(rank, statistics.getOrDefault(rank, 0) + 1);
    }

    public double calculateProfitRate(int purchasedAmount) {
        double totalPrizeAmount = statistics.entrySet().stream()
                .mapToDouble(entry -> (entry.getKey().getPrizeAmount() * entry.getValue()))
                .sum();
        return (totalPrizeAmount / purchasedAmount) * PERCENTAGE_MULTIPLIER;
    }

    public Map<Rank, Integer> getStatistics() {
        return Map.copyOf(statistics);
    }
}
