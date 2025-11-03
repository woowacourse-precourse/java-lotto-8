package lotto.domain;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

public class LottoResult {
    private final Map<Rank, Integer> statistics;

    public LottoResult(Map<Rank, Integer> statistics) {
        this.statistics = new EnumMap<>(statistics);
    }

    public long getTotalPrize() {
        return statistics.entrySet().stream()
                .mapToLong(entry -> entry.getKey().getPrizeMoney() * entry.getValue())
                .sum();
    }

    public double calculateProfitRate(long purchaseAmount) {
        long totalPrize = getTotalPrize();
        if (purchaseAmount == 0) {
            return 0.0;
        }

        double rate = (double) totalPrize / purchaseAmount * 100.0;

        return Math.round(rate * 10) / 10.0;
    }

    public int getRankCount(Rank rank) {
        return statistics.getOrDefault(rank, 0);
    }

    public Map<Rank, Integer> getStatistics() {
        return Collections.unmodifiableMap(statistics);
    }
}
