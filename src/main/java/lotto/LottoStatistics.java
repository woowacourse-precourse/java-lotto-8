package lotto;

import java.util.Collections;
import java.util.Map;

public class LottoStatistics {
    private final Map<Rank, Integer> results;

    LottoStatistics(Map<Rank, Integer> results) {
        this.results = results;
    }

    Map<Rank, Integer> getResults() {
        return Collections.unmodifiableMap(results);
    }

    public double calculateProfitRate(int purchaseAmount) {
        long totalPrize = 0;
        for (Map.Entry<Rank, Integer> entry : results.entrySet()) {
            totalPrize += entry.getKey().getPrize() * entry.getValue();
        }
        return (double) totalPrize / purchaseAmount * 100.0;
    }
}
