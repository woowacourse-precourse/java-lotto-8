package lotto.domain.vo;

import lotto.exception.ErrorCode;
import lotto.exception.InvalidInputException;

public class LottoNumber {
    public static final int MIN = 1;
    public static final int MAX = 45;

    private final int value;

    public LottoNumber(int value) {
        validateRange(value);
        this.value = value;
    }

    private void validateRange(int value) {
        if (value < MIN || value > MAX) {
            throw new InvalidInputException(ErrorCode.INVALID_LOTTO_NUMBER_RANGE);
        }
    }

    public int value() {
        return value;
    }
}
