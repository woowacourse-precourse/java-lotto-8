package lotto.domain;

import lotto.exception.WinningLottoError;

public class WinningLotto {
    private final Lotto lotto;
    private final BonusNumber bonusNumber;

    public WinningLotto(Lotto lotto, BonusNumber bonusNumber) {
        validate(lotto, bonusNumber);
        this.lotto = lotto;
        this.bonusNumber = bonusNumber;
    }

    public Lotto getLotto() {
        return lotto;
    }

    public BonusNumber getBonusNumber() {
        return bonusNumber;
    }

    public Rank calculateRank(Lotto otherLotto) {
        return Rank.from(
                otherLotto.countMatchedNumbersWith(lotto),
                otherLotto.isMatchedNumbersWith(bonusNumber)
        );
    }

    private void validate(Lotto lotto, BonusNumber bonusNumber) {
        validateLottoAndBonusNumberNotNull(lotto, bonusNumber);
        validateLottoAndBonusNumberNoDuplication(lotto, bonusNumber);
    }

    private void validateLottoAndBonusNumberNotNull(Lotto lotto, BonusNumber bonusNumber) {
        if (lotto == null) {
            throw new IllegalArgumentException(WinningLottoError.LOTTO_NULL_INVALID.getMessage());
        }
        if (bonusNumber == null) {
            throw new IllegalArgumentException(WinningLottoError.BONUS_NUMBER_NULL_INVALID.getMessage());
        }
    }

    private void validateLottoAndBonusNumberNoDuplication(Lotto lotto, BonusNumber bonusNumber) {
        if (lotto.getNumbers().contains(bonusNumber.getNumber())) {
            throw new IllegalArgumentException(WinningLottoError.LOTTO_AND_BONUS_NUMBER_DUPLICATED.getMessage());
        }
    }
}
