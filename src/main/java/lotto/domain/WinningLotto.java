package lotto.domain;

import lotto.Lotto;
import lotto.constant.LottoConstants;
import lotto.constant.Message;

public class WinningLotto {
    private final Lotto winningNumbers;
    private final int bonusNumber;

    public WinningLotto(Lotto winningNumbers, int bonusNumber) {
        validateBonusNumber(winningNumbers, bonusNumber);
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    private void validateBonusNumber(Lotto winningNumbers, int bonusNumber) {
        validateBonusRange(bonusNumber);
        validateBonusDuplicate(winningNumbers, bonusNumber);
    }

    private void validateBonusRange(int bonusNumber) {
        if (bonusNumber < LottoConstants.LOTTO_MIN_NUMBER
                || bonusNumber > LottoConstants.LOTTO_MAX_NUMBER) {
            throw new IllegalArgumentException(Message.ERROR_INVALID_BONUS_RANGE);
        }
    }

    private void validateBonusDuplicate(Lotto winningNumbers, int bonusNumber) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(Message.ERROR_DUPLICATE_BONUS_NUMBER);
        }
    }

    public Rank match(Lotto lotto) {
        int matchCount = winningNumbers.countMatches(lotto);
        boolean bonusMatch = lotto.contains(bonusNumber);
        return Rank.valueOf(matchCount, bonusMatch);
    }
}
