package lotto.domain;

import java.util.Map;
import java.util.stream.Collectors;
import static java.util.stream.Collectors.collectingAndThen;
import static java.util.stream.Collectors.groupingBy;

public class Result {
    private final Map<Rank, Integer> winningResult;

    private Result(Map<Rank, Integer> winningResult) {
        this.winningResult = winningResult;
    }

    public static Result of(Lottos lottos, WinningCombination winningCombination) {
        Map<Rank, Integer> winningResult = lottos.getLottos().stream()
                .map(lotto -> findRank(winningCombination, lotto))
                .collect(groupingBy(
                        rank -> rank,
                        collectingAndThen(Collectors.counting(), Long::intValue)));

        return new Result(winningResult);
    }

    private static Rank findRank(WinningCombination winningCombination, Lotto lotto) {
        int matchCount = winningCombination.countMatches(lotto.getNumbers());
        boolean bonusMatched = winningCombination.isBonusMatched(lotto.getNumbers());

        return Rank.findRank(matchCount, bonusMatched);
    }

    public long getPrize() {
        return winningResult.entrySet().stream()
                .mapToLong(e -> e.getKey().getPrize() * e.getValue())
                .sum();
    }

    public Map<Rank, Integer> getResult() {
        return Map.copyOf(winningResult);
    }
}
