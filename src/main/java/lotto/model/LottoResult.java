package lotto.model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LottoResult {
    private final Lotto winningLotto;
    private final int bonusNumber;
    private final Map<PrizeEnum, Integer> result = new HashMap<>();

    public LottoResult(Lotto winningLotto, int bonusNumber) {
        this.winningLotto = winningLotto;
        this.bonusNumber = bonusNumber;
        for (PrizeEnum rank : PrizeEnum.values()) {
            result.put(rank, 0);
        }
    }

    public void calculateResult(List<Lotto> userLottos) {
        for (Lotto lotto : userLottos) {
            int matchCount = countMatch(lotto);
            boolean bonusMatch = containsBonus(lotto);
            PrizeEnum rank = PrizeEnum.findRank(matchCount, bonusMatch);
            result.put(rank, result.get(rank) + 1);
        }
    }

    private int countMatch(Lotto lotto) {
        int matchCount = 0;
        for (int number : lotto.getNumbers()) {
            if (winningLotto.getNumbers().contains(number)) {
                matchCount++;
            }
        }
        return matchCount;
    }

    private boolean containsBonus(Lotto lotto) {
        for (int number : lotto.getNumbers()) {
            if (number == bonusNumber) {
                return true;
            }
        }
        return false;
    }

    public Map<PrizeEnum, Integer> getResult() {
        return result;
    }
}
