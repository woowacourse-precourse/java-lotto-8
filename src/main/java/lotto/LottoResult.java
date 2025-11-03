package lotto;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LottoResult {
    private final Map<Rank, Integer> result;
    private final int purchaseAmount;

    public LottoResult(List<Lotto> lottos, WinningLotto winningLotto, int purchaseAmount) {
        this.result = calculateResult(lottos, winningLotto);
        this.purchaseAmount = purchaseAmount;
    }

    private Map<Rank, Integer> calculateResult(List<Lotto> lottos, WinningLotto winningLotto) {
        Map<Rank, Integer> rankCount = initializeRankCount();
        for (Lotto lotto : lottos) {
            Rank rank = winningLotto.match(lotto);
            if (rank.isWinning()) {
                rankCount.put(rank, rankCount.get(rank) + 1);
            }
        }
        return rankCount;
    }

    private Map<Rank, Integer> initializeRankCount() {
        Map<Rank, Integer> rankCount = new HashMap<>();
        for (Rank rank : Rank.values()) {
            if (rank.isWinning()) {
                rankCount.put(rank, 0);
            }
        }
        return rankCount;
    }

    public int getCountByRank(Rank rank) {
        return result.getOrDefault(rank, 0);
    }

    public double calculateProfitRate() {
        long totalPrize = calculateTotalPrize();
        return Math.round((double) totalPrize / purchaseAmount * 1000) / 10.0;
    }

    private long calculateTotalPrize() {
        long total = 0;
        for (Map.Entry<Rank, Integer> entry : result.entrySet()) {
            total += (long) entry.getKey().getPrize() * entry.getValue();
        }
        return total;
    }
}
