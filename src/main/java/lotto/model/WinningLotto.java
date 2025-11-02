package lotto.model;

import java.util.List;

public class WinningLotto {
    private final List<Integer> winningNumbers;
    private final int bonusNumber;

    public WinningLotto(List<Integer> winningNumbers, int bonusNumber) {
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    public Rank match(Lotto lotto) {
        int matchCount = lotto.countMatch(winningNumbers);
        boolean bonusMatch = lotto.containsBonusNumber(bonusNumber);
        return Rank.of(matchCount, bonusMatch);
    }
}
