package lotto.domain;

import lotto.exception.BonusNumberError;

public class BonusNumber {
    private static final int BONUS_NUMBER_MAX = 45;
    private static final int BONUS_NUMBER_MIN = 1;

    private final int number;

    public BonusNumber(int number) {
        validate(number);
        this.number = number;
    }

    public int getNumber() {
        return number;
    }

    private void validate(int number) {
        validateNumbersRangeOneToFortyFive(number);
    }

    private static void validateNumbersRangeOneToFortyFive(int number) {
        if (number < BONUS_NUMBER_MIN || number > BONUS_NUMBER_MAX) {
            throw new IllegalArgumentException(BonusNumberError.INVALID_BONUS_NUMBER_RANGE.getMessage());
        }
    }
}
