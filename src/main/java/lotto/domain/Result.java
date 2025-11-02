package lotto.domain;

import java.util.HashMap;
import java.util.Map;

public class Result {
    private final Map<Rank, Integer> winningResult;

    private Result(Map<Rank, Integer> winningResult) {
        this.winningResult = winningResult;
    }

    public static Result of(Lottos lottos, WinningCombination winningCombination) {
        Map<Rank, Integer> winningResult = new HashMap<>();
        for (Lotto lotto : lottos.getLottos()) {
            int matchCount = winningCombination.countMatches(lotto.getNumbers());
            boolean bonusMatched = winningCombination.isBonusMatched(lotto.getNumbers());
            Rank rank = Rank.findRank(matchCount, bonusMatched);
            int rankCount = winningResult.getOrDefault(rank, 0);
            winningResult.put(rank, rankCount + 1);
        }
        return new Result(winningResult);
    }

    public Map<Rank, Integer> getResult() {
        return Map.copyOf(winningResult);
    }

    public long getPrize() {
        long prize = 0;
        for (Rank rank : winningResult.keySet()) {
            prize += (long) rank.getPrize() * winningResult.get(rank);
        }
        return prize;
    }
}
