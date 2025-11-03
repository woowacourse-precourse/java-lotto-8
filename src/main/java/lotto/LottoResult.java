package lotto;

import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoResult {

    private final Map<Rank, Integer> stats;

    public LottoResult(List<Lotto> userLottos, WinningLotto winningLotto) {
        this.stats = calculateStats(userLottos, winningLotto);
    }

    private Map<Rank, Integer> calculateStats(List<Lotto> userLottos, WinningLotto winningLotto) {
        Map<Rank, Integer> resultStats = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            if (rank != Rank.MISS) {
                resultStats.put(rank, 0);
            }
        }

        for (Lotto lotto : userLottos) {
            Rank rank = winningLotto.calculateRank(lotto);
            if (rank != Rank.MISS) {
                resultStats.put(rank, resultStats.get(rank) + 1);
            }
        }
        return resultStats;
    }

    public double calculateProfitRate(int purchaseAmount) {
        long totalPrize = 0;
        for (Map.Entry<Rank, Integer> entry : stats.entrySet()) {
            totalPrize += entry.getKey().getPrize() * entry.getValue();
        }

        if (purchaseAmount == 0) {
            return 0.0;
        }
        return ((double) totalPrize / purchaseAmount) * 100.0;
    }

    public Map<Rank, Integer> getStats() {
        return Collections.unmodifiableMap(stats);
    }
}