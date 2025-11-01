package lotto.domain;

import lotto.Lotto;

import java.util.List;

public class LottoService {
    private int totalPrize = 0;

    public void evaluateResults(List<Lotto> lottos, Lotto answer, int bonus) {
        for(Lotto lotto: lottos) {
            int matches = 0;
            LottoResult result;
            for(int num : lotto.getNumbers()) {
                if(answer.getNumbers().contains(num)) {
                    matches++;
                }
            }
            boolean hasBonus = lotto.getNumbers().contains(bonus);
            result = LottoResult.findGrade(matches, hasBonus);
            Counter.getInstance().increment(result);
            totalPrize += result.getPrize();
        }
    }

    public int getTotalPrize() {
        return totalPrize;
    }
}
