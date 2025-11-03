package lotto.domain;

import java.util.List;

public class WinningLotto {

    private final List<Integer> winningNumbers;
    private final int bonusNumber;

    public WinningLotto(List<Integer> winningNumbers, int bonusNumber) {
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    public Rank match(Lotto lotto) {
        long matchCount = lotto.getNumbers().stream()
                .filter(winningNumbers::contains)
                .count();

        boolean bonusMatch = lotto.getNumbers().contains(bonusNumber);

        return Rank.valueOf((int) matchCount, bonusMatch);
    }
}
