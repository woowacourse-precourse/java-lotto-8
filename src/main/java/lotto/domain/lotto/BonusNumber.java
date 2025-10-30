package lotto.domain.lotto;

import lotto.interfaces.adapter.outbound.ErrorMessages;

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
            throw new IllegalArgumentException(ErrorMessages.LOTTO_NUMBER_OUT_OF_RANGE.formatObject());
        }
    }

    private boolean isOutOfRange(int number) {
        return number < LOTTO_NUMBER_MIN || number > LOTTO_NUMBER_MAX;
    }
}
