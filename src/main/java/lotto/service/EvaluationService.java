package lotto.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lotto.model.Lotto;
import lotto.model.RankType;

public class EvaluationService {

    public Map<RankType, Integer> evaluate(List<Lotto> lottos, List<Integer> winningNumbers, int bonusNumber) {
        Map<RankType, Integer> result = new HashMap<>();
        for (Lotto lotto : lottos) {
            int match = LottoMatcher.countMatches(lotto, winningNumbers);
            boolean bonusMatch = LottoMatcher.isBonusMatch(lotto, bonusNumber);
            RankType rank = RankResolver.resolve(match, bonusMatch);
            result.put(rank, result.getOrDefault(rank, 0) + 1);
        }
        return result;
    }
}