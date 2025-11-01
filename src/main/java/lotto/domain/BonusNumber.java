package lotto.domain;

import lotto.exception.ErrorMessage;

public class BonusNumber {
    private final int number;

    public BonusNumber(int number) {
        validateRange(number);
        this.number = number;
    }

    private void validateRange(int number) {
        if (number < 1 || number > 45) {
            throw new IllegalArgumentException(ErrorMessage.NUMBER_NOT_IN_VALID_RANGE.getErrorMessage());
        }
    }

    public int getNumber() {
        return number;
    }
}
