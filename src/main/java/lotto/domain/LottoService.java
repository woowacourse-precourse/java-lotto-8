package lotto.domain;

import lotto.Lotto;
import lotto.domain.WinningLotto;

import java.util.List;

public class LottoService {
    public int evaluateResults(List<Lotto> lottos, WinningLotto winningLotto) {
        Lotto answer = winningLotto.getLotto();
        int bonus = winningLotto.getBonusNumber();

        int currentTotalPrize = 0;
        for(Lotto lotto: lottos) {
            int matches = getMatches(lotto, answer);
            LottoResult result;

            boolean hasBonus = lotto.getNumbers().contains(bonus);
            result = LottoResult.findGrade(matches, hasBonus);
            Counter.getInstance().increment(result);
            currentTotalPrize += result.getPrize();
        }
        return currentTotalPrize;
    }

    private int getMatches(Lotto lotto, Lotto answer){
        int matches = 0;
        for(int num : lotto.getNumbers()) {
            if(answer.getNumbers().contains(num)) {
                matches++;
            }
        }
        return matches;
    }
}