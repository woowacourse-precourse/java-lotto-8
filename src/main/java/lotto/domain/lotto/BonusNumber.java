package lotto.domain.lotto;

import lotto.domain.exception.lotto.OutOfRangeException;

public class BonusNumber {
    private static final int LOTTO_NUMBER_MIN = 1;
    private static final int LOTTO_NUMBER_MAX = 45;
    private final int number;

    public BonusNumber(int number) {
        outOfRangeValidate(number);
        this.number = number;
    }

    public int getNumber() {
        return number;
    }

    private void outOfRangeValidate(int number) {
        if (isOutOfRange(number)) {
            throw new OutOfRangeException(String.valueOf(number));
        }
    }

    private boolean isOutOfRange(int number) {
        return number < LOTTO_NUMBER_MIN || number > LOTTO_NUMBER_MAX;
    }
}
