package lotto.domain;

import java.util.EnumMap;
import java.util.Map;

public class WinningResult {
    private final Map<Rank, Integer> result;

    public WinningResult() {
        this.result = new EnumMap<>(Rank.class);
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

    public int getCount(Rank rank) {
        return result.getOrDefault(rank, 0);
    }

    public long getTotalPrize() {
        return result.entrySet().stream()
                .mapToLong(entry -> (long) entry.getKey().getPrize() * entry.getValue())
                .sum();
    }

    public double calculateProfitRate(int purchaseAmount) {
        return (double) getTotalPrize() / purchaseAmount * 100;
    }
}
