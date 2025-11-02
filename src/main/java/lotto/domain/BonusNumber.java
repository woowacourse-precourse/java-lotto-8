package lotto.domain;

import lotto.exception.InputError;
import lotto.exception.InvalidInputException;

public class BonusNumber {
    private static final int BONUS_NUMBER_MAX = 45;
    private static final int BONUS_NUMBER_MIN = 1;

    private final int number;

    public BonusNumber(int number) {
        validate(number);
        this.number = number;
    }

    public BonusNumber(BonusNumber bonusNumber) {
        this(bonusNumber.getNumber());
    }

    public int getNumber() {
        return number;
    }

    private void validate(int number) {
        validateNumbersRangeOneToFortyFive(number);
    }

    private static void validateNumbersRangeOneToFortyFive(int number) {
        if (number < BONUS_NUMBER_MIN || number > BONUS_NUMBER_MAX) {
            throw new InvalidInputException(InputError.LOTTO_RANGE.getMessage());
        }
    }
}
