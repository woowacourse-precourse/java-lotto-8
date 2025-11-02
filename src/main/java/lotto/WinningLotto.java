package lotto;

import java.util.List;

public class WinningLotto {
    private final Lotto winningLotto;
    private final int bonusNumber;

    public WinningLotto(List<Integer> winningNumbers, int bonusNumber) {
        this.winningLotto = new Lotto(winningNumbers);
        Validator.validateDuplicateBonus(winningNumbers, bonusNumber);
        this.bonusNumber = bonusNumber;
    }

    // 구매한 로또와 비교하여 등수를 반환
    public Rank match(Lotto purchasedLotto) {
        int matchCount = purchasedLotto.countMatchingNumbers(this.winningLotto);
        boolean hasBonus = purchasedLotto.containsNumber(this.bonusNumber);

        return Rank.valueOf(matchCount, hasBonus);
    }
}
