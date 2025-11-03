package lotto.domain;

import java.util.EnumMap;
import java.util.Map;

public class Result {

    private final Map<Rank, Integer> counts = new EnumMap<>(Rank.class);
    private int totalCount = 0;

    public Result() {
        for (Rank rank : Rank.values()) {
            counts.put(rank, 0);
        }
    }

    public void addCount(Rank rank) {
        counts.put(rank, counts.get(rank) + 1);
        totalCount++;
    }

    public int getCount(Rank rank) {
        return counts.get(rank);
    }

    private long getTotalPrize() {
        long sum = 0L;
        for (Rank rank : Rank.values()) {
            sum += (long) counts.get(rank) * rank.getPrize();
        }
        return sum;
    }

    public double getProfitRate() {
        if (totalCount == 0) {
            return 0.0;
        }
        long totalPrize = getTotalPrize();
        long totalCost = totalCount * 1_000L;
        return ((double) totalPrize / totalCost) * 100;
    }

}
