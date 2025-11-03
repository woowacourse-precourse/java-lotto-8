package lotto;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LottoGame {
    public static Map<LottoResult, Integer> play(List<Lotto> lottos, List<Integer> winningNumbers, int bonusNumber) {
        Map<LottoResult, Integer> results = new HashMap<>();

        for (Lotto lotto : lottos) {
            int matchCount = ResultCalculator.getMatchCount(lotto.getNumbers(), winningNumbers);
            boolean hasBonus = ResultCalculator.hasBonus(lotto.getNumbers(), bonusNumber);

            LottoResult result = LottoResult.valueOf(matchCount, hasBonus);
            results.put(result, results.getOrDefault(result, 0) + 1);
        }

        return results;
    }
}