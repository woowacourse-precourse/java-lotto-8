package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.WinningGrade;
import lotto.domain.WinningResult;

import java.util.List;

public class WinningService {
    public WinningResult calculateWinningResult(List<Lotto> lottos, List<Integer> winningNumbers, Integer bonusNumber) {
        WinningResult winningResult = new WinningResult();
        for (Lotto lotto : lottos) {
            int matchCount = lotto.countMatchingNumbers(winningNumbers);
            boolean hasBonus = shouldCheckBonus(matchCount) && lotto.containsNumber(bonusNumber);
            winningResult.addWinning(WinningGrade.findGrade(matchCount, hasBonus));
        }
        return winningResult;
    }

    private boolean shouldCheckBonus(int matchCount) {
        return matchCount == 5;
    }

    public double calculateProfitRate(long totalPrize, int purchaseAmount) {
        return Math.round((double) totalPrize / purchaseAmount * 100 * 10) / 10.0;
    }
}
