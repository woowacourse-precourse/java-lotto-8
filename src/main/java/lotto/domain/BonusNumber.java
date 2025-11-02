package lotto.domain;

import lotto.exception.ErrorMessage;

public class BonusNumber {
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;

    private final int bonusNumber;

    private BonusNumber(int bonusNumber) {
        this.bonusNumber = bonusNumber;
    }

    public static BonusNumber from(Integer input, WinningNumbers winningNumbers) {
        validateNotNull(input);
        BonusNumber bonusNumber = new BonusNumber(input);
        bonusNumber.validateRange();
        bonusNumber.validateDuplicate(winningNumbers);
        return bonusNumber;
    }

    public int value() {
        return bonusNumber;
    }

    private static void validateNotNull(Integer input) {
        if (input == null) {
            throw new IllegalArgumentException(ErrorMessage.BONUS_NUMBER_NOT_NUMBER.message());
        }
    }

    private void validateRange() {
        if (bonusNumber < MIN_NUMBER || bonusNumber > MAX_NUMBER) {
            throw new IllegalArgumentException(ErrorMessage.BONUS_NUMBER_OUT_OF_RANGE.message());
        }
    }

    private void validateDuplicate(WinningNumbers winningNumbers) {
        if (winningNumbers.numbers().contains(bonusNumber)) {
            throw new IllegalArgumentException(ErrorMessage.BONUS_NUMBER_DUPLICATE.message());
        }
    }
}
