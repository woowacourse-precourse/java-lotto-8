package domain;

import java.util.EnumMap;
import java.util.Map;

public class Result {
    private final Map<Rank, Integer> counts = new EnumMap<>(Rank.class);
    private final long totalPrize;
    private final double yieldPercent;

    public Result(Map<Rank, Integer> counts, long purchaseAmount) {
        for (Rank r : Rank.values()) this.counts.put(r, counts.getOrDefault(r, 0));
        this.totalPrize = this.counts.entrySet().stream()
                .mapToLong(e -> (long) e.getKey().prize * e.getValue())
                .sum();
        if (purchaseAmount == 0) {
            this.yieldPercent = 0.0;
            return;
        }

        this.yieldPercent = (totalPrize * 100.0) / purchaseAmount;

    }

    public Map<Rank, Integer> getCounts() { return counts; }
    public long getTotalPrize() { return totalPrize; }
    public double getYieldPercent() { return yieldPercent; }
}

