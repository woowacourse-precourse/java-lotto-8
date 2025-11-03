package lotto.service;

import lotto.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class ResultCalculator {

    public Map<Rank, Integer> tally(List<Lotto> lottos, WinningNumbers winning) {
        Map<Rank, Integer> result = new EnumMap<>(Rank.class);
        for (Lotto lotto : lottos) {
            int match = winning.matchCount(lotto);
            boolean bonus = winning.bonusMatched(lotto);
            Rank rank = Rank.of(match, bonus);
            result.put(rank, result.getOrDefault(rank, 0) + 1);
        }
        return result;
    }
}
