package lotto.util;

import lotto.exception.ErrorMessage;

public class LottoNumberValidator {
    private static final int MIN_LOTTO_NUMBER = 1;
    private static final int MAX_LOTTO_NUMBER = 45;

    private LottoNumberValidator() {

    }

    public static void validateLottoNumberRange(int number) {
        if (number < MIN_LOTTO_NUMBER || number > MAX_LOTTO_NUMBER) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_INVALID_LOTTO_NUMBER_RANGE);
        }
    }
}
