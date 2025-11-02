package lotto.model;

import lotto.util.ErrorMessage;

public enum LottoNumber {
    MIN(1), MAX(45);

    private final int value;

    LottoNumber(int value) {
        this.value = value;
    }

    public static void validate(int number) {
        if (number < MIN.value || number > MAX.value) {
            throw new IllegalArgumentException(ErrorMessage.OUT_OF_RANGE);
        }
    }
}
