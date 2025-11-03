package lotto.domain;

import lotto.util.Constants;

public class WinningLotto {
    private final Lotto lotto;
    private final int bonusNumber;

    public WinningLotto(Lotto lotto, int bonusNumber) {
        validateBonusNumber(lotto, bonusNumber);
        this.lotto = lotto;
        this.bonusNumber = bonusNumber;
    }

    private void validateBonusNumber(Lotto lotto, int bonusNumber) {
        if (bonusNumber < Constants.MIN_LOTTO_NUMBER || bonusNumber > Constants.MAX_LOTTO_NUMBER) {
            throw new IllegalArgumentException(Constants.ERROR_INVALID_LOTTO_NUMBER_RANGE);
        }
        if (lotto.getNumbers().contains(bonusNumber)) {
            throw new IllegalArgumentException(Constants.ERROR_DUPLICATE_BONUS_NUMBER);
        }
    }

    public Lotto getLotto() {
        return lotto;
    }

    public int getBonusNumber() {
        return bonusNumber;
    }

}
