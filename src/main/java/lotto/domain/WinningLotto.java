package lotto.domain;

import lotto.exception.ErrorStatus;
import lotto.constants.LottoConstants;

public class WinningLotto {
    private final Lotto winningLotto;
    private final int bonusNumber;

    public WinningLotto(Lotto winningLotto, int bonusNumber) {
        validateBonusNumber(winningLotto, bonusNumber);
        this.winningLotto = winningLotto;
        this.bonusNumber = bonusNumber;
    }

    private void validateBonusNumber(Lotto winningLotto, int bonusNumber) {
        if (bonusNumber < LottoConstants.MIN_LOTTO_NUMBER || bonusNumber > LottoConstants.MAX_LOTTO_NUMBER) {
            throw new IllegalArgumentException(ErrorStatus.INVALID_BONUS_RANGE.getMessage());
        }
        if (winningLotto.contains(bonusNumber)) {
            throw new IllegalArgumentException(ErrorStatus.DUPLICATE_BONUS_NUMBER.getMessage());
        }
    }

    public Rank match(Lotto userLotto) {
        int matchCount = userLotto.countMatch(winningLotto);
        boolean matchBonus = userLotto.contains(bonusNumber);

        return Rank.valueOf(matchCount, matchBonus);
    }
}
