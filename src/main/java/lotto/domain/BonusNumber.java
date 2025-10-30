package lotto.domain;

import lotto.exception.ErrorMessage;

public class BonusNumber {
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;

    private final int bonusNumber;

    public BonusNumber(int bonusNumber) {
        validate(bonusNumber);
        this.bonusNumber = bonusNumber;
    }

    public boolean isMatching(Lotto lotto) {
        return lotto.contains(bonusNumber);
    }

    private void validate(int bonusNumber) {
        if (bonusNumber < MIN_NUMBER || bonusNumber > MAX_NUMBER) {
            throw new IllegalArgumentException(
                ErrorMessage.INVALID_BONUS_NUMBER_RANGE.getMessage());
        }
    }
}
