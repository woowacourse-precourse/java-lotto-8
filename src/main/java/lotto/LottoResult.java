package lotto;

import java.util.HashMap;
import java.util.Map;

public class LottoResult {
    private final Map<Rank, Integer> result;

    public LottoResult() {
        this.result = new HashMap<>();
        initializeResult();
    }

    private void initializeResult() {
        for (Rank rank : Rank.values()) {
            if (rank.isWinning()) {
                result.put(rank, 0);
            }
        }
    }

    public void addRank(Rank rank) {
        if (rank.isWinning()) {
            result.put(rank, result.get(rank) + 1);
        }
    }

    public int getCountByRank(Rank rank) {
        return result.getOrDefault(rank, 0);
    }

    public double calculateProfitRate(int purchaseAmount) {
        long totalPrize = calculateTotalPrize();
        return (double) totalPrize / purchaseAmount * 100;
    }

    private long calculateTotalPrize() {
        return result.entrySet().stream()
                .mapToLong(entry -> (long) entry.getKey().getPrize() * entry.getValue())
                .sum();
    }
}