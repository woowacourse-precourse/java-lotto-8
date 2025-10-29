package lotto.domain;

import static lotto.common.constants.ErrorMessage.ERROR_RANGE;
import static lotto.common.constants.LottoConstant.LOTTO_MAX_NUMBER;
import static lotto.common.constants.LottoConstant.LOTTO_MIN_NUMBER;
import static lotto.common.exception.ExceptionFactory.illegalArgumentException;

public record BonusNumber(int bonusNumber) {

    public BonusNumber {
        if (bonusNumber < LOTTO_MIN_NUMBER || bonusNumber > LOTTO_MAX_NUMBER) {
            throw illegalArgumentException(ERROR_RANGE);
        }
    }

    public int getBonusNumber () {
        return bonusNumber;
    }
}
