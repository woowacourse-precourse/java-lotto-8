package lotto.domain;

import lotto.common.ErrorMessage;
import lotto.common.LottoConstants;

public class BonusNumber {

    private final int number;

    public BonusNumber(int number) {
        validate(number);
        this.number = number;
    }

    private void validate(int number) {
        validateBonusNumberRange(number);
    }

    private void validateBonusNumberRange(int number) {
        if (number < LottoConstants.LOTTO_MIN_NUMBER || number > LottoConstants.LOTTO_MAX_NUMBER) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_WINNING_NUMBER_RANGE.getMessage());
        }
    }

    public int getNumber() {
        return number;
    }
}
