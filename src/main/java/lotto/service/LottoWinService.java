package lotto.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;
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

    public BigDecimal rateOfReturn(int money, Map<LottoRank, Integer> winningResult) {
        LottoValidator.isValidatePurchasingMoney(money);
        if (winningResult.isEmpty()) {
            return BigDecimal.ZERO.setScale(1);
        }

        BigDecimal sum = calculateTotalPrize(winningResult);
        if (sum.compareTo(BigDecimal.ZERO) == 0 || money == 0) {
            return BigDecimal.ZERO.setScale(1);
        }

        return sum
                .multiply(BigDecimal.valueOf(100))
                .divide(BigDecimal.valueOf(money), 1, RoundingMode.HALF_UP);
    }

    private BigDecimal calculateTotalPrize(Map<LottoRank, Integer> winningResult) {
        BigDecimal sum = BigDecimal.ZERO;

        for (Map.Entry<LottoRank, Integer> rankEntry : winningResult.entrySet()) {
            BigDecimal rankTotalPrize = getRankPrize(rankEntry);
            sum = sum.add(rankTotalPrize);
        }
        return sum;
    }

    private BigDecimal getRankPrize(Entry<LottoRank, Integer> rankEntry) {
        LottoRank rank = rankEntry.getKey();

        BigDecimal prizeMoney = BigDecimal.valueOf(rank.getPrize());
        BigDecimal count = BigDecimal.valueOf(rankEntry.getValue());

        return prizeMoney.multiply(count);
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
