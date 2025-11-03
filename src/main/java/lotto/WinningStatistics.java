package lotto;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class WinningStatistics {
    private final Map<Rank, Integer> statistics;
    private final int totalPurchaseAmount;

    public WinningStatistics(List<Lotto> lottos, WinningNumbers winningNumbers, int purchaseAmount) {
        this.statistics = new EnumMap<>(Rank.class);
        this.totalPurchaseAmount = purchaseAmount;
        initializeStatistics();
        calculateStatistics(lottos, winningNumbers);
    }

    private void initializeStatistics() {
        for (Rank rank : Rank.values()) {
            if (rank != Rank.NONE) {
                statistics.put(rank, 0);
            }
        }
    }

    private void calculateStatistics(List<Lotto> lottos, WinningNumbers winningNumbers) {
        for (Lotto lotto : lottos) {
            Rank rank = winningNumbers.match(lotto);
            if (rank != Rank.NONE) {
                statistics.put(rank, statistics.get(rank) + 1);
            }
        }
    }

    public int getWinningCount(Rank rank) {
        return statistics.getOrDefault(rank, 0);
    }

    public double calculateProfitRate() {
        long totalPrize = 0;
        for (Map.Entry<Rank, Integer> entry : statistics.entrySet()) {
            totalPrize += (long) entry.getKey().getPrize() * entry.getValue();
        }
        return (double) totalPrize / totalPurchaseAmount * 100;
    }
}