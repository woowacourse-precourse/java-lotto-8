package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.WinningGrade;
import lotto.domain.WinningResult;

import java.util.List;

public class WinningService {

    public WinningResult calculateResults(List<Lotto> lottos, Lotto winningLotto, int bonusNumber) {
        WinningResult winningResult = new WinningResult();
        List<Integer> winningNumbers = winningLotto.getNumbers();
        for (Lotto lotto : lottos) {
            WinningGrade grade = determineGrade(lotto, winningNumbers, bonusNumber);
            winningResult.addWinning(grade);
        }
        return winningResult;
    }

    private WinningGrade determineGrade(Lotto lotto, List<Integer> winningNumbers, int bonusNumber) {
        int matchCount = lotto.countMatchingNumbers(winningNumbers);
        boolean hasBonus = shouldCheckBonus(matchCount) && lotto.containsNumber(bonusNumber);
        return WinningGrade.findGrade(matchCount, hasBonus);
    }

    private boolean shouldCheckBonus(int matchCount) {
        return matchCount == 5;
    }

    public double calculateProfitRate(long totalPrize, int purchaseAmount) {
        return Math.round((double) totalPrize / purchaseAmount * 100 * 10) / 10.0;
    }
}
