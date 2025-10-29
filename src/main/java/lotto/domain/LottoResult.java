package lotto.domain;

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
            results.put(rank, 0);
        }
    }

    public void add(Rank rank) {
        results.put(rank, results.get(rank) + 1);
    }

    public int getCountByRank(Rank rank) {
        return results.get(rank);
    }

    public double calculateReturnRate(int purchaseAmount) {
        int totalPrize = calculateTotalPrize();
        return (double) totalPrize / purchaseAmount * 100;
    }

    private int calculateTotalPrize() {
        return results.keySet().stream()
                .mapToInt(rank -> rank.calculatePrize(results.get(rank)))
                .sum();
    }
}
