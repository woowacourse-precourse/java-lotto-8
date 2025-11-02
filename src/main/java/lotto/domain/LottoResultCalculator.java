package lotto.domain;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LottoResultCalculator {

    public Map<LottoRank, Integer> calculateResults(Lottos purchasedLottos, List<Integer> winningNumbers, int bonusNumber) {
        Map<LottoRank, Integer> result = new HashMap<>();

        for (Lotto lotto : purchasedLottos.getLottos()) {
            int matchCount = countMatchingNumbers(lotto, winningNumbers);
            boolean hasBonus = lotto.getNumbers().contains(bonusNumber);
            LottoRank rank = LottoRank.of(matchCount, hasBonus);

            result.put(rank, result.getOrDefault(rank, 0) + 1);
        }

        return result;
    }

    private int countMatchingNumbers(Lotto lotto, List<Integer> winningNumbers) {
        return (int) lotto.getNumbers().stream().
                filter(winningNumbers::contains)
                .count();
    }



}
