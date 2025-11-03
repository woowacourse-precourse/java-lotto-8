package lotto.domain;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Result {
    private final Map<Rank, Integer> rankCount = new EnumMap<>(Rank.class);

    public Result() {
        for (Rank rank : Rank.values()) {
            rankCount.put(rank, 0);
        }
    }

    public void calculate(List<Lotto> lottos, WinningLotto winningLotto) {
        for (Lotto lotto : lottos) {
            Rank rank = winningLotto.checkRank(lotto);
            rankCount.put(rank, rankCount.get(rank) + 1);
        }
    }

    public int getTotalPrize() {
        return rankCount.entrySet().stream()
                .mapToInt(e -> e.getKey().getPrize() * e.getValue())
                .sum();
    }

    public int getRankCount(Rank rank) {
        return rankCount.get(rank);
    }

    public double calculateYield() {
        int totalPrize = rankCount.entrySet().stream()
                .mapToInt(e -> e.getKey().getPrize() * e.getValue())
                .sum();
        int purchaseAmount = 1000 * rankCount.values().stream().mapToInt(Integer::intValue).sum();
        return (double) totalPrize / purchaseAmount * 100;
    }
}
