package lotto.model;

import java.util.EnumMap;
import java.util.Map;

public class LottoResult {
    private final Map<Rank, Integer> results;

    public LottoResult() {
        this.results = new EnumMap<>(Rank.class);
        initializeResults();
    }

    private void initializeResults() {
        for (Rank rank : Rank.values()) {
            if (rank != Rank.NONE) {
                results.put(rank, 0);
            }
        }
    }

    public void addRank(Rank rank) {
        if (rank == Rank.NONE) {
            return;
        }
        results.put(rank, results.get(rank) + 1);
    }

    public int getCount(Rank rank) {
        return results.getOrDefault(rank, 0);
    }

    public double calculateProfitRate(int purchaseAmount){
        long totalPrize = calculateTotalPrize();
        return (double) totalPrize / purchaseAmount * 100;
    }

    private long calculateTotalPrize() {
        return results.entrySet().stream()
                .mapToLong(entry -> (long) entry.getKey().getPrize() * entry.getValue())
                .sum();
    }

    public Map<Rank, Integer> getResults() {
        return results;
    }
}
