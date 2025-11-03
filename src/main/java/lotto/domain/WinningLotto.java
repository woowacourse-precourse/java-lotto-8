package lotto.domain;

import lotto.util.LottoValidator;

import java.util.List;

public class WinningLotto {

    private final Lotto winningNumbers;
    private final int bonusNumber;

    public WinningLotto(List<Integer> winningNumbers, int bonusNumber) {
        this.winningNumbers = new Lotto(winningNumbers);
        validateBonusNumber(bonusNumber, winningNumbers);
        this.bonusNumber = bonusNumber;
    }

    public Rank calculateRank(Lotto userLotto) {
        int matchCount = userLotto.countMatch(this.winningNumbers);
        boolean matchBonus = userLotto.contains(this.bonusNumber);

        return Rank.valueOf(matchCount, matchBonus);
    }

    private void validateBonusNumber(int bonusNumber, List<Integer> winningNumbers) {
        LottoValidator.validateBonusNumberRules(bonusNumber, winningNumbers);
    }
}