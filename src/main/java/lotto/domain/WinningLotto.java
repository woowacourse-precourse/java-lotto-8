package lotto.domain;

import lotto.exception.ErrorCode;
import lotto.util.constant.LottoConstant;

public class WinningLotto {

    private final Lotto winnningLotto;
    private final Integer bonusNumber;

    public WinningLotto(Lotto winnningLotto, Integer bonusNumber) {
        validate(winnningLotto, bonusNumber);
        this.winnningLotto = winnningLotto;
        this.bonusNumber = bonusNumber;
    }

    private void validate(Lotto winningLotto, Integer bonusNumber) {
        validateBonusNumber(bonusNumber);
        validateWinningLottoContainsBonus(winningLotto, bonusNumber);
    }

    private void validateBonusNumber(Integer bonusNumber) {
        if (bonusNumber < LottoConstant.MINIMUM_LOTTO_NUMBER || bonusNumber > LottoConstant.MAXIMUM_LOTTO_NUMBER) {
            throw new IllegalArgumentException(ErrorCode.INVALID_BONUS_NUMBER.getMessage());
        }
    }

    private void validateWinningLottoContainsBonus(Lotto winningLotto, Integer bonusNumber) {
        if (winningLotto.contains(bonusNumber)) {
            throw new IllegalArgumentException(ErrorCode.DUPLICATED_BONUS_NUMBER.getMessage());
        }
    }

    public LottoPrize judge(Lotto lotto) {
        int correctCount = lotto.compare(winnningLotto);
        boolean isBonus = lotto.contains(bonusNumber);
        return LottoPrize.getPrize(correctCount, isBonus);
    }
}
