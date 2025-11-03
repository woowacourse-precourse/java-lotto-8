package lotto.domain;

import java.util.HashMap;
import java.util.List;

public class LottoMatcher {
    private static final int MATCH_COUNT_FIVE = 5;

    public static HashMap<LottoRank, Integer> match(List<Lotto> lottos, WinningLotto winningLotto) {
        HashMap<LottoRank, Integer> result = new HashMap<>();
        for (Lotto lotto : lottos) {
            int matchCount = countMatchedNumbers(lotto, winningLotto);
            boolean bonusMatch = false;
            if (matchCount == MATCH_COUNT_FIVE) {
                bonusMatch = isBonusMatched(lotto, winningLotto.getBonusNumber().getNumber());
            }
            LottoRank rank = LottoRank.of(matchCount, bonusMatch);
            result.put(rank, result.getOrDefault(rank, 0) + 1);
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
