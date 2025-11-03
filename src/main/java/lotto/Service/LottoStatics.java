package lotto.Service;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import lotto.Domain.Rank;

public class LottoStatics {
    private static final double PERCENTAGE_MULTIPLIER = 100.0;

    private final Map<Rank, Integer> statistics;
    private final int totalPurchaseAmount;

    public LottoStatics(List<Rank> ranks, int totalPurchaseAmount) {
        this.statistics = createStatistics(ranks);
        this.totalPurchaseAmount = totalPurchaseAmount;
    }

    private Map<Rank, Integer> createStatistics(List<Rank> ranks) {
        Map<Rank, Integer> stats = new EnumMap<>(Rank.class);
        initializeStatistics(stats);
        countRanks(ranks, stats);
        return stats;
    }

    private void initializeStatistics(Map<Rank, Integer> stats) {
        stats.put(Rank.FIFTH, 0);
        stats.put(Rank.FOURTH, 0);
        stats.put(Rank.THIRD, 0);
        stats.put(Rank.SECOND, 0);
        stats.put(Rank.FIRST, 0);
    }

    private void countRanks(List<Rank> ranks, Map<Rank, Integer> stats) {
        for (Rank rank : ranks) {
            if (rank.isWinning()) {
                stats.put(rank, stats.get(rank) + 1);
            }
        }
    }

    public int getCount(Rank rank) {
        return statistics.get(rank);
    }

    public double calculateProfitRate() {
        long totalPrize = calculateTotalPrize();
        return Math.round((double) totalPrize / totalPurchaseAmount * PERCENTAGE_MULTIPLIER * 10) / 10.0;
    }

    private long calculateTotalPrize() {
        return statistics.entrySet().stream()
                .mapToLong(entry -> (long) entry.getKey().getPrize() * entry.getValue())
                .sum();
    }
}
