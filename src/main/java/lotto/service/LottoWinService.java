package lotto.service;

import static lotto.constants.LottoConstant.MAXIMUM_NUMBER;
import static lotto.constants.LottoConstant.MINIMUM_NUMBER;
import static lotto.exception.LottoErrorMessage.DUPLICATED_LOTTO_NUMBER;
import static lotto.exception.LottoErrorMessage.LOTTO_NUMBER_OUT_OF_RANGE;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lotto.model.Lotto;
import lotto.model.LottoMatcher;
import lotto.model.LottoRank;

public class LottoWinService {

    public Map<LottoRank, Integer> getWinningResult(int bonusNumber, List<Integer> winningNumbers, List<Lotto> lottos) {
        validateLottoNumbers(bonusNumber, winningNumbers);
        LottoMatcher matcher = new LottoMatcher(bonusNumber, winningNumbers);

        Map<LottoRank, Integer> rankResult = new HashMap<>();

        for (int lottoIndex = 0; lottoIndex < lottos.size(); lottoIndex++) {
            Lotto lotto = lottos.get(lottoIndex);
            List<Integer> lottoNumber = lotto.get();

            int winningCount = matcher.countWinningNumber(lottoNumber);
            boolean isHasBonus = matcher.isHasBonusNumber(lottoNumber);

            LottoRank rank = LottoRank.from(winningCount, isHasBonus);

            if (rank == null) {
                continue;
            }

            int count = 1;
            if (rankResult.get(rank) != null) {
                count += rankResult.get(rank); // 등수 count 누적
            }
            rankResult.put(rank, count);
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

    private void validateLottoNumbers(int bonusNumber, List<Integer> winningNumbers) {
        List<Integer> lottoNumbers = new ArrayList<>(winningNumbers);
        lottoNumbers.add(bonusNumber);

        Set<Integer> notDuplicatedNumbers = new HashSet<>(lottoNumbers);

        if (lottoNumbers.size() != notDuplicatedNumbers.size()) {
            throw new IllegalArgumentException(DUPLICATED_LOTTO_NUMBER.getMessage());
        }

        boolean isOutOfRangeNumber = lottoNumbers.stream()
                .anyMatch((num) -> num > MAXIMUM_NUMBER || num < MINIMUM_NUMBER);

        if (isOutOfRangeNumber) {
            throw new IllegalArgumentException(LOTTO_NUMBER_OUT_OF_RANGE.getMessage());
        }
    }
}
