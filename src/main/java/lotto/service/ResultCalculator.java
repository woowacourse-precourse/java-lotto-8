package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.Money;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class ResultCalculator {
    public Map<Rank, Integer> calculate(List<Lotto> lottos, WinningNumbers winning) {
        Map<Rank, Integer> stats = new EnumMap<>(Rank.class);
        for (Rank r : Rank.values()) {
            stats.put(r, 0);
        }

        for (Lotto l : lottos) {
            int matchedCount = winning.matchCount(l);
            boolean matchedBonus = winning.bonusMatched(l);
            Rank rank = Rank.result(matchedCount, matchedBonus);
            stats.put(rank, stats.get(rank) + 1);
        }

        return stats;
    }

    public long totalPrize(Map<Rank, Integer> stats) {
        return Money.sumPrize(stats);
    }


}
