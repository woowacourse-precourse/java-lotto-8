package lotto;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WinningResult {
    private static final int LOTTO_PRICE = 1000;
    private final Map<WinningRank, Integer> rankCount;
    private final int purchaseAmount;

    public WinningResult(List<Lotto> lottos, Lotto winningLotto, int bonusNumber, int purchaseAmount) {
        this.rankCount = calculateRankCount(lottos, winningLotto, bonusNumber);
        this.purchaseAmount = purchaseAmount;
    }

    private Map<WinningRank, Integer> calculateRankCount(List<Lotto> lottos, Lotto winningLotto, int bonusNumber) {
        Map<WinningRank, Integer> rankCount = initializeRankCount();
        for (Lotto lotto : lottos) {
            WinningRank rank = determineRank(lotto, winningLotto, bonusNumber);
            rankCount.put(rank, rankCount.get(rank) + 1);
        }
        return rankCount;
    }

    private Map<WinningRank, Integer> initializeRankCount() {
        Map<WinningRank, Integer> rankCount = new HashMap<>();
        for (WinningRank rank : WinningRank.values()) {
            rankCount.put(rank, 0);
        }
        return rankCount;
    }

    private WinningRank determineRank(Lotto lotto, Lotto winningLotto, int bonusNumber) {
        int matchCount = lotto.countMatchingNumbers(winningLotto);
        boolean hasBonus = lotto.contains(bonusNumber);
        return WinningRank.determine(matchCount, hasBonus);
    }

    public Map<WinningRank, Integer> getRankCount() {
        return new HashMap<>(rankCount);
    }

    public int calculateTotalPrize() {
        int totalPrize = 0;
        for (WinningRank rank : rankCount.keySet()) {
            totalPrize += rank.getPrize() * rankCount.get(rank);
        }
        return totalPrize;
    }

    public double calculateReturnRate() {
        if (purchaseAmount == 0) {
            return 0.0;
        }
        int totalPrize = calculateTotalPrize();
        return Math.round((double) totalPrize / purchaseAmount * 10000.0) / 100.0;
    }
}

