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

    public ProfitRate calculateProfitRate(Money spentMoney) {
        return ProfitRate.from(totalPrize(), spentMoney);
    }

    private long totalPrize() {
        return rankCounts.entrySet().stream()
                .mapToLong(entry -> entry.getKey().calculatePrize(entry.getValue()))
                .sum();
    }
}
