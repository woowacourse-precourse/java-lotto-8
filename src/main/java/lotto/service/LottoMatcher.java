package lotto.service;

import java.util.List;
import lotto.model.Lotto;

public class LottoMatcher {
    public static int countMatches(Lotto lotto, List<Integer> winningNumbers) {
        int matchCount = 0;

        List<Integer> numbers = lotto.getNumbers();
        for (int number : numbers) {
            if (winningNumbers.contains(number)) {
                matchCount++;
            }
        }

        return matchCount;
    }

    public static boolean isBonusMatch(Lotto lotto, int bonusNumber) {
        List<Integer> numbers = lotto.getNumbers();
        return numbers.contains(bonusNumber);
    }
}
