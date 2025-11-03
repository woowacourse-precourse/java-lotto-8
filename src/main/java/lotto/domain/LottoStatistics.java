package lotto.domain;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LottoStatistics {
    private final Map<Rank, Long> rankCounts;
    private final int purchaseAmount;

    public LottoStatistics(List<Rank> ranks, int purchaseAmount) {
        this.rankCounts = countRanks(ranks);
        this.purchaseAmount = purchaseAmount;
    }

    private Map<Rank, Long> countRanks(List<Rank> ranks) {
        return ranks.stream()
                .collect(Collectors.groupingBy(rank -> rank, Collectors.counting()));
    }

    public long getCountByRank(Rank rank) {
        return rankCounts.getOrDefault(rank, 0L);
    }

    public double calculateProfitRate() {
        long totalPrize = calculateTotalPrize();
        return (double) totalPrize / purchaseAmount * 100;
    }

    private long calculateTotalPrize() {
        return rankCounts.entrySet().stream()
                .mapToLong(entry -> entry.getKey().getPrize() * entry.getValue())
                .sum();
    }

    public Map<Rank, Long> getRankCounts() {
        return Map.copyOf(rankCounts);
    }
}
