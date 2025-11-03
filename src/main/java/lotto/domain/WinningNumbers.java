package lotto.domain;

import static lotto.constants.ErrorMessage.DUPLICATE_BONUS_NUMBER;
import static lotto.constants.ErrorMessage.INVALID_BONUS_RANGE;
import static lotto.constants.LottoNumbers.MAX_NUMBER;
import static lotto.constants.LottoNumbers.MIN_NUMBER;

public class WinningNumbers {
    private final Lotto winningNumbers;
    private final int bonusNumber;

    public WinningNumbers(Lotto winningNumbers, int bonusNumber) {
        validate(winningNumbers, bonusNumber);
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    public Rank checkRank(Lotto lotto) {
        int matchCount = winningNumbers.countMatches(lotto);
        boolean hasBonus = lotto.contains(bonusNumber);
        return Rank.of(matchCount, hasBonus);
    }

    private void validate(Lotto winningNumbers, int bonusNumber) {
        validateBonusNumber(bonusNumber);
        validateDuplicateNumbers(winningNumbers, bonusNumber);
    }

    private void validateDuplicateNumbers(Lotto winningNumbers, int bonusNumber) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(DUPLICATE_BONUS_NUMBER);
        }
    }

    private void validateBonusNumber(int bonusNumber) {
        if (bonusNumber > MAX_NUMBER || bonusNumber < MIN_NUMBER) {
            throw new IllegalArgumentException(INVALID_BONUS_RANGE);
        }
    }
}
