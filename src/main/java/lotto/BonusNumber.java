package lotto;

import lotto.constant.ErrorMessage;

public class BonusNumber {
    private final int number;
    
    public BonusNumber(int number) {
        validateRange(number);
        this.number = number;
    }

    private static void validateRange(int number) {
        if (number < 1 || number > 45) {
            throw new IllegalArgumentException(ErrorMessage.BONUS_INVALID_RANGE.getMessage());
        }
    }

    public int getNumber() {
        return number;
    }
}