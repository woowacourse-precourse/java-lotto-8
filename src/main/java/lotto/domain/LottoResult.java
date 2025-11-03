package lotto.domain;

import lotto.Lotto;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoResult {

    private final Map<Rank, Integer> result = new EnumMap<>(Rank.class);

    public LottoResult(List<Lotto> lottos, Lotto winningLotto, int bonusNumber) {
        for (Lotto lotto : lottos) {
            Rank rank = calculateRank(lotto, winningLotto, bonusNumber);
            result.merge(rank, 1, Integer::sum);
        }
    }

    private Rank calculateRank(Lotto lotto, Lotto winningLotto, int bonusNumber) {
        int matchCount = countMatch(lotto, winningLotto);
        boolean bonusMatch = lotto.getNumbers().contains(bonusNumber);
        return Rank.valueOf(matchCount, bonusMatch);
    }

    private int countMatch(Lotto lotto, Lotto winningLotto) {
        return (int) lotto.getNumbers().stream()
                .filter(winningLotto.getNumbers()::contains)
                .count();
    }

    public Map<Rank, Integer> getResult() {
        return result;
    }

    public long calculateTotalPrize() {
        return result.entrySet().stream()
                .mapToLong(entry -> entry.getKey().getPrize() * entry.getValue())
                .sum();
    }
}