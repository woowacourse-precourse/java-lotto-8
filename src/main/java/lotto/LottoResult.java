package lotto;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoResult {
    private final Map<LottoRank, Integer> rankCounts;
    private final int totalPurchaseAmount;

    public LottoResult(List<Lotto> lottos, WinningLotto winningLotto, int totalPurchaseAmount) {
        this.rankCounts = calculateRankCounts(lottos, winningLotto);
        this.totalPurchaseAmount = totalPurchaseAmount;
    }

    private Map<LottoRank, Integer> calculateRankCounts(List<Lotto> lottos, WinningLotto winningLotto) {
        Map<LottoRank, Integer> counts = initializeRankCounts();
        for (Lotto lotto : lottos) {
            LottoRank rank = winningLotto.match(lotto);
            counts.put(rank, counts.get(rank) + 1);
        }
        return counts;
    }

    private Map<LottoRank, Integer> initializeRankCounts() {
        Map<LottoRank, Integer> counts = new EnumMap<>(LottoRank.class);
        for (LottoRank rank : LottoRank.values()) {
            counts.put(rank, 0);
        }
        return counts;
    }

    public int getRankCount(LottoRank rank) {
        return rankCounts.getOrDefault(rank, 0);
    }

    public long calculateTotalPrize() {
        long totalPrize = 0;
        for (LottoRank rank : LottoRank.values()) {
            totalPrize += (long) rank.getPrize() * rankCounts.get(rank);
        }
        return totalPrize;
    }

    public double calculateProfitRate() {
        if (totalPurchaseAmount == 0) {
            return 0.0;
        }
        long totalPrize = calculateTotalPrize();
        return Math.round((totalPrize * 100.0 / totalPurchaseAmount) * 10.0) / 10.0;
    }
}

