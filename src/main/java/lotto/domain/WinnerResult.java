package lotto.domain;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class WinnerResult {
    private final Map<Rank, Integer> statistics;

    private WinnerResult(Map<Rank, Integer> statistics) {
        this.statistics = statistics;
    }

    public static WinnerResult of(List<Lotto> userLottos, WinningLotto winningLotto) {
        Map<Rank, Integer> stats = initializeStatisticsMap();

        for (Lotto userLotto : userLottos) {
            Rank rank = winningLotto.calculateRank(userLotto);
            stats.put(rank, stats.get(rank) + 1);
        }

        return new WinnerResult(stats);
    }

    private static Map<Rank, Integer> initializeStatisticsMap() {
        Map<Rank, Integer> stats = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            stats.put(rank, 0);
        }
        return stats;
    }

    public long calculateTotalPrizeMoney() {
        long totalPrize = 0L;
        for (Rank rank : statistics.keySet()) {
            long prize = rank.getPrizeMoney();
            int count = getCount(rank);
            totalPrize += (prize * count);
        }
        return totalPrize;
    }

    public double calculateProfitRate(int purchaseAmount) {
        long totalPrize = calculateTotalPrizeMoney();

        if (purchaseAmount == 0) {
            return 0.0;
        }

        return (double) totalPrize / purchaseAmount * 100.0;
    }

    public int getCount(Rank rank) {
        return statistics.getOrDefault(rank, 0);
    }
}
