package lotto.validation;

import lotto.error.ErrorMessages;
import lotto.util.LottoConstants;

public class BonusNumberValidator implements NumberValidation<Integer> {

    @Override
    public int validate(Integer bonusNumber) {
        if (bonusNumber < LottoConstants.MIN || bonusNumber > LottoConstants.MAX) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_LOTTO_NUMBER_RANGE);
        }
        return bonusNumber;
    }
}
