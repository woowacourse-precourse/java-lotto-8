package lotto.domain;

import static lotto.domain.Lotto.LOTTO_NUMBER_MAX;
import static lotto.domain.Lotto.LOTTO_NUMBER_MIN;
import static lotto.exception.ErrorMessageConstants.INVALID_LOTTO_RANGE;

public class BonusNumber {
    private final int value;

    private BonusNumber(int value) {
        validateRange(value);
        this.value = value;
    }

    public static BonusNumber of(int value) {
        return new BonusNumber(value);
    }

    private static void validateRange(int value) {
        if (value < LOTTO_NUMBER_MIN || value > LOTTO_NUMBER_MAX) {
            throw new IllegalArgumentException(INVALID_LOTTO_RANGE);
        }
    }

    public int getValue() {
        return value;
    }

    public boolean equals(int value) {
        return this.value == value;
    }
}
