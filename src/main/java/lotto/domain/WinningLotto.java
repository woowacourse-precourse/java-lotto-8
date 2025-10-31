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

    private void validate(Lotto lotto, BonusNumber bonusNumber) {
        validateLottoAndBonusNumberNotNull(lotto, bonusNumber);
        validateLottoAndBonusNumberNoDuplication(lotto, bonusNumber);
    }

    private static void validateLottoAndBonusNumberNotNull(Lotto lotto, BonusNumber bonusNumber) {
        if (lotto == null) {
            throw new IllegalArgumentException(WinningLottoError.INVALID_LOTTO_NULL.getMessage());
        }
        if (bonusNumber == null) {
            throw new IllegalArgumentException(WinningLottoError.INVALID_BONUS_NUMBER_NULL.getMessage());
        }
    }

    private static void validateLottoAndBonusNumberNoDuplication(Lotto lotto, BonusNumber bonusNumber) {
        if (lotto.getNumbers().contains(bonusNumber.getNumber())) {
            throw new IllegalArgumentException(WinningLottoError.DUPLICATED_LOTTO_AND_BONUS_NUMBER.getMessage());
        }
    }
}
