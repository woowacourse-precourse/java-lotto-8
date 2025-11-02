package lotto.domain;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LottoResult {
    private final Map<Rank, Integer> rankCounts;
    private final int totalPurchaseAmount;

    private LottoResult(Map<Rank, Integer> rankCounts, int totalPurchaseAmount) {
        this.rankCounts = rankCounts;
        this.totalPurchaseAmount = totalPurchaseAmount;
    }

    public static LottoResult calculate(List<Lotto> lottos, WinningLotto winningLotto) {
        Map<Rank, Integer> rankCounts = initializeRankCounts();
        
        for (Lotto lotto : lottos) {
            Rank rank = winningLotto.match(lotto);
            if (rank.isWinning()) {
                rankCounts.put(rank, rankCounts.get(rank) + 1);
            }
        }
        
        int totalPurchaseAmount = lottos.size() * 1000;
        return new LottoResult(rankCounts, totalPurchaseAmount);
    }

    private static Map<Rank, Integer> initializeRankCounts() {
        Map<Rank, Integer> counts = new HashMap<>();
        counts.put(Rank.FIFTH, 0);
        counts.put(Rank.FOURTH, 0);
        counts.put(Rank.THIRD, 0);
        counts.put(Rank.SECOND, 0);
        counts.put(Rank.FIRST, 0);
        return counts;
    }

    public int getTotalPrize() {
        return rankCounts.entrySet().stream()
                .mapToInt(entry -> entry.getKey().getPrize() * entry.getValue())
                .sum();
    }

    public double getReturnRate() {
        if (totalPurchaseAmount == 0) {
            return 0.0;
        }
        return (double) getTotalPrize() / totalPurchaseAmount * 100;
    }

    public Map<Rank, Integer> getRankCounts() {
        return new HashMap<>(rankCounts);
    }

    public int getTotalPurchaseAmount() {
        return totalPurchaseAmount;
    }
}