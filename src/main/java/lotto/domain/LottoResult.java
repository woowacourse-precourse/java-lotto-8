package lotto.domain;

import java.util.Collections;
import java.util.Map;

public class LottoResult {

    private final Map<Rank, Integer> statistics;
    private final long totalPrize;

    public LottoResult(Map<Rank, Integer> statistics) {
        this.statistics = statistics;
        this.totalPrize = calculateTotalPrize();
    }

    private long calculateTotalPrize() {
        return statistics.entrySet().stream()
                .mapToLong(entry -> entry.getKey().getPrizeMoney() * entry.getValue())
                .sum();
    }

    public double calculateProfitRate(long purchaseAmount) {
        if (purchaseAmount == 0) {
            return 0.0;
        }
        return (double) totalPrize / purchaseAmount * 100.0;
    }

    public Map<Rank, Integer> getStatistics() {
        return Collections.unmodifiableMap(statistics);
    }
}
