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
}
