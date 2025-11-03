package lotto;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WinningResult {
    private final Map<WinningRank, Integer> rankCount;

    public WinningResult(List<Lotto> lottos, Lotto winningLotto, int bonusNumber) {
        this.rankCount = calculateRankCount(lottos, winningLotto, bonusNumber);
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
}

