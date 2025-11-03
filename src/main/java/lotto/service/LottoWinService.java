package lotto.service;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import lotto.model.Lotto;
import lotto.model.LottoMatcher;
import lotto.model.LottoRank;
import lotto.validator.LottoValidator;

public class LottoWinService {

    public Map<LottoRank, Integer> getWinningResult(int bonusNumber, Set<Integer> winningNumbers, Set<Lotto> lottos) {
        validateLottoNumbers(bonusNumber, winningNumbers);
        LottoMatcher matcher = new LottoMatcher(bonusNumber, winningNumbers);

        Map<LottoRank, Integer> rankResult = new HashMap<>();
        for (Lotto lotto : lottos) {
            Set<Integer> lottoNumbers = new HashSet<>(lotto.getNumbers());
            LottoRank rank = getLottoRank(lottoNumbers, matcher);

            if (rank == null) {
                continue;
            }
            rankResult.put(rank, rankResult.getOrDefault(rank, 0) + 1);
        }
        return rankResult;
    }

    public double rateOfReturn(int money, Map<LottoRank, Integer> winningResult) {
        double sum = 0.0;

        if (winningResult.isEmpty()) {
            return sum;
        }

        for (Map.Entry<LottoRank, Integer> rankEntry : winningResult.entrySet()) {
            LottoRank rank = rankEntry.getKey();

            int prizeMoney = rank.getPrize();
            int count = rankEntry.getValue();

            sum += (double) prizeMoney * count;
        }
        return sum / money * 100;
    }

    private void validateLottoNumbers(int bonusNumber, Set<Integer> winningNumbers) {
        LottoValidator.validateDuplicatedLottoNumber(winningNumbers);
        LottoValidator.validateDuplicatedBonusNumber(bonusNumber, winningNumbers);

        LottoValidator.validateRangeOfLottoNumbers(winningNumbers);
        LottoValidator.validateRangeOfLottoNumber(bonusNumber);
    }

    private LottoRank getLottoRank(Set<Integer> lottoNumbers, LottoMatcher matcher) {
        int winningCount = matcher.countWinningNumber(lottoNumbers);
        boolean isHasBonus = matcher.isHasBonusNumber(lottoNumbers);

        LottoRank rank = LottoRank.from(winningCount, isHasBonus);
        return rank;
    }
}
