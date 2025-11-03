package lotto;

import static lotto.constants.ErrorMessage.*;

import lotto.validator.LottoNumberValidator;

public class WinningLotto {
    private final Lotto winningNumbers;
    private final int bonusNumber;

    public WinningLotto(Lotto winningNumbers, int bonusNumber) {
        validateBonusNumber(winningNumbers, bonusNumber);
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    private void validateBonusNumber(Lotto winningNumbers, int bonusNumber) {
        LottoNumberValidator.validateBonusRange(bonusNumber);
        validateBonusNotDuplicate(winningNumbers, bonusNumber);
    }

    private void validateBonusNotDuplicate(Lotto winningNumbers, int bonusNumber) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(DUPLICATE_BONUS_NUMBER);
        }
    }

    public Rank match(Lotto lotto) {
        int matchCount = winningNumbers.countMatch(lotto);
        boolean matchBonus = lotto.contains(bonusNumber);
        return Rank.of(matchCount, matchBonus);
    }
}
