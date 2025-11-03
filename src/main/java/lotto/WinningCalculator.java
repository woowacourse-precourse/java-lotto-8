package lotto;

import java.util.List;

public class WinningCalculator {
    public WinningResult calculate(List<Lotto> lottos, Lotto winningLotto, int bonusNumber) {
        WinningResult result = new WinningResult();
        for (Lotto lotto : lottos) {
            LottoRank rank = determineRank(lotto, winningLotto, bonusNumber);
            result.addRank(rank);
        }
        return result;
    }

    private LottoRank determineRank(Lotto lotto, Lotto winningLotto, int bonusNumber) {
        int matchCount = lotto.countMatchingNumbers(winningLotto);
        boolean hasBonus = lotto.contains(bonusNumber);
        return LottoRank.findRank(matchCount, hasBonus);
    }
}
