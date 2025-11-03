package lotto.model;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class ResultCalculator {

    public Map<Rank, Integer> calculate(List<Lotto> lottos, WinningLotto winningLotto) {
        Map<Rank, Integer> results = new EnumMap<>(Rank.class);

        for (Lotto lotto : lottos) {
            Rank rank = getRank(new Lotto(new ArrayList<>(lotto.getNumbers())), winningLotto);
            results.put(rank, results.getOrDefault(rank, 0) + 1);
        }
        return results;
    }

    private Rank getRank(Lotto lotto, WinningLotto winningLotto) {
        int matchCount = countMatches(lotto.getNumbers(), winningLotto.getWinningLotto().getNumbers());
        boolean bonusMatched = lotto.getNumbers().contains(winningLotto.getBonusNumber());
        return Rank.valueOf(matchCount, bonusMatched);
    }

    private int countMatches(List<Integer> userNumbers, List<Integer> winningNumbers) {
        return (int) userNumbers.stream()
                .filter(winningNumbers::contains)
                .count();
    }
}
