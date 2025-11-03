package lotto.domain;

import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

public class LottoResult {
    private final Map<Rank, Integer> statistics;

    public LottoResult() {
        this.statistics = new EnumMap<>(Rank.class);
        Arrays.stream(Rank.values())
                .forEach(rank -> statistics.put(rank, 0));
    }

    public void addResult(Rank rank) {
        statistics.put(rank, statistics.getOrDefault(rank, 0) + 1);
    }

    public Map<Rank, Integer> getStatistics() {
        return Collections.unmodifiableMap(statistics);
    }

    public double calculateProfitRate(LottoPurchaseAmount purchaseAmount) {
        long totalPrize = calculateTotalPrize();
        int totalAmount = purchaseAmount.getAmount();

        if (totalAmount == 0) {
            return 0.0;
        }

        return (double) totalPrize / totalAmount * 100.0;
    }

    public long calculateTotalPrize() {
        return statistics.entrySet().stream()
                .mapToLong(entry -> (long) entry.getKey().getPrizeMoney() * entry.getValue())
                .sum();
    }
}
