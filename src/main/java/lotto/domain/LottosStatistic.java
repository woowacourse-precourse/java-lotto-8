package lotto.domain;

import java.util.Map;

public class LottosStatistic {

    private final Map<Rank, Integer> rankCounts;

    public LottosStatistic(Map<Rank, Integer> rankCounts) {
        this.rankCounts = Map.copyOf(rankCounts);
    }

    public int getCount(Rank rank) {
        return rankCounts.getOrDefault(rank, 0);
    }

    public double calculateYield(Money spentMoney) {
        return (double) totalPrize() / spentMoney.value() * 100;
    }

    private long totalPrize() {
        return rankCounts.entrySet().stream()
                .mapToLong(this::prizeForRank)
                .sum();
    }

    private long prizeForRank(Map.Entry<Rank, Integer> entry) {
        long prize = entry.getKey().prize();
        int count = entry.getValue();
        return prize * count;
    }
}
