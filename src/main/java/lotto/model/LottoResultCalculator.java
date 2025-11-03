package lotto.model;

import java.util.ArrayList;
import java.util.List;

public class LottoResultCalculator {
    public List<LottoRank> getResult(Lottos lottos, Lotto mylotto, int bonusNumber) {
        List<LottoRank> results = new ArrayList<>();

        for (Lotto lotto : lottos.getLottos()) {
            int matchCount = lottoNumberMatch(lotto, mylotto);
            boolean matchBonus = bonusNumberMatch(lotto, bonusNumber);
            LottoRank rank = LottoRank.valueOf(matchCount, matchBonus);
            results.add(rank);
        }
        return results;
    }

    private int lottoNumberMatch(Lotto lotto, Lotto winningLotto) {
        int count = 0;
        for (int number : winningLotto.getNumbers()) {
            if (lotto.getNumbers().contains(number)) {
                count++;
            }
        }
        return count;
    }

    private boolean bonusNumberMatch(Lotto lotto, int bonusNumber) {
        boolean bonusMatch = false;
        for (int number : lotto.getNumbers()) {
            if (number == bonusNumber) {
                bonusMatch = true;
                break;
            }
        }
        return bonusMatch;
    }
}