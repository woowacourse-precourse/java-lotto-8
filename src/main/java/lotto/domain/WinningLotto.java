package lotto.domain;

import lotto.exception.ErrorCode;

public class WinningLotto {

    private final Lotto winningNumbers;
    private final LottoNumber bonusNumber;

    public WinningLotto(Lotto winningNumbers, int bonusNumber) {
        this.bonusNumber = new LottoNumber(bonusNumber);
        validateBonusNumber(winningNumbers, this.bonusNumber);
        this.winningNumbers = winningNumbers;
    }

    private void validateBonusNumber(Lotto winningNumbers, LottoNumber bonusNumber) {
        if (winningNumbers.hasNumber(bonusNumber)) {
            throw new IllegalArgumentException(ErrorCode.DUPLICATE_BONUS_NUMBER.getMessage());
        }
    }

    public Rank match(Lotto lotto) {
        int matchCount = winningNumbers.countMatch(lotto);
        boolean matchBonus = lotto.hasNumber(bonusNumber);
        return Rank.valueOf(matchCount, matchBonus);
    }
}
