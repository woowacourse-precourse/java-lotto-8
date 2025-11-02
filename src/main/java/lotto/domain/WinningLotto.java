package lotto.domain;

import lotto.exception.InputError;
import lotto.exception.InvalidInputException;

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
            throw new InvalidInputException(InputError.LOTTO_NULL.getMessage());
        }
        if (bonusNumber == null) {
            throw new InvalidInputException(InputError.BONUS_NULL.getMessage());
        }
    }

    private void validateLottoAndBonusNumberNoDuplication(Lotto lotto, BonusNumber bonusNumber) {
        if (lotto.getNumbers().contains(bonusNumber.getNumber())) {
            throw new InvalidInputException(InputError.LOTTO_AND_BONUS_DUPLICATED.getMessage());
        }
    }
}
