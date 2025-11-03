package lotto.domain.number;

import static lotto.constant.ErrorMessage.INVALID_LOTTO_RANGE;

import lotto.domain.lotto.LottoAttribute;

public record Number(int value) {
    public Number {
        validate(value);
    }

    private void validate(int value) {
        if (value < LottoAttribute.MIN.getValue() || value > LottoAttribute.MAX.getValue()) {
            throw new IllegalArgumentException(INVALID_LOTTO_RANGE);
        }
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
