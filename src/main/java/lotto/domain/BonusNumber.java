package lotto.domain;

import lotto.global.constant.LottoConstant;
import lotto.global.constant.message.ErrorMessage;

public class BonusNumber {
    private final int bonusNumber;

    public BonusNumber(int bonusNumber) {
        validateRange(bonusNumber);
        this.bonusNumber = bonusNumber;
    }

    private void validateRange(int bonusNumber) {
        if (bonusNumber < LottoConstant.MIN_LOTTO_NUMBER || bonusNumber > LottoConstant.MAX_LOTTO_NUMBER) {
            throw new IllegalArgumentException(ErrorMessage.NUMBER_OUT_OF_RANGE.getText());
        }
    }

    public int getBonusNumber() {
        return bonusNumber;
    }
}
