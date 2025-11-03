package lotto;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Calculator {
    public Map<Rank, Integer> calculateStatistics(List<Lotto> lottos, WinningLotto winningLotto) {
        Map<Rank, Integer> statistics = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            statistics.put(rank, 0);
        }

        for (Lotto lotto : lottos) {
            Rank rank = lotto.match(winningLotto);
            statistics.put(rank, statistics.get(rank) + 1);
        }
        return statistics;
    }

    public double calculateProfitRate(Map<Rank, Integer> statistics, int purchaseAmount) {
        long totalPrize = 0;
        for (Map.Entry<Rank, Integer> entry : statistics.entrySet()) {
            totalPrize += (long) entry.getKey().getPrize() * entry.getValue();
        }

        if (purchaseAmount == 0) {
            return 0.0;
        }

        return (double) totalPrize / purchaseAmount * 100.0;
    }
}
