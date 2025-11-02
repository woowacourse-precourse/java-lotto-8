package lotto.domain;

import java.util.HashMap;
import java.util.List;

public class LottoMatcher {

    public static  HashMap<LottoRank, Integer> match(List<Lotto> lottos, WinningLotto winningLotto) {
        HashMap<LottoRank, Integer> result = new HashMap<>();
        for (int i = 0; i < lottos.size(); i++) {
            Lotto lotto = lottos.get(i);
            int matchCount = countMatchedNumbers(lotto, winningLotto);
            boolean bonusMatch = false;
            if (matchCount == 5) {
                bonusMatch = isBonusMatched(lotto, winningLotto.getBonusNumber().getNumber());
            }
            result.put(LottoRank.of(matchCount, bonusMatch), result.getOrDefault(LottoRank.of(matchCount, bonusMatch), 0) + 1);
        }
        return result;
    }

    private static int countMatchedNumbers(Lotto lotto, WinningLotto winningLotto) {
        int count = 0;
        for (int number : lotto.getNumbers()) {
            if (winningLotto.getWinningNumber().contains(number)) {
                count++;
            }
        }
        return count;
    }

    private static boolean isBonusMatched(Lotto lotto, int bonusNUmber) {
        return lotto.getNumbers().contains(bonusNUmber);
    }
}
