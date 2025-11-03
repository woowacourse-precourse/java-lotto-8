package lotto.domain;

import java.util.List;
import lotto.util.ValidationUtils;

public class WinningLotto {

    private final Lotto winningLotto;
    private final int bonus;

    public WinningLotto(List<Integer> numbers, int bonus) {
        ValidationUtils.validateWinningNumbers(numbers);
        ValidationUtils.validateNumberRange(bonus);
        ValidationUtils.validateBonusDuplicate(numbers, bonus);
        this.winningLotto = new Lotto(numbers);
        this.bonus = bonus;
    }

    public Rank match(Lotto lotto) {
        int matchCount = lotto.countMatch(winningLotto.getNumbers());
        boolean bonusMatch = lotto.contains(bonus);
        return Rank.of(matchCount, bonusMatch);
    }
}
