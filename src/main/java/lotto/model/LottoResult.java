package lotto.model;

import java.util.ArrayList;
import java.util.List;

public class LottoResult {
    public List<LottoMatchResult> getResult(Lottos lottos, Lotto mylotto, int bonusNumber) {
        List<LottoMatchResult> results = new ArrayList<>();

        for (Lotto lotto : lottos.getLottos()) {
            int matchCount = lottoNumberMatch(lotto, mylotto);
            boolean bonusMatch = bonusNumberMatch(lotto, bonusNumber);

            results.add(new LottoMatchResult(matchCount, bonusMatch));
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
            }
        }
        return bonusMatch;
    }
}