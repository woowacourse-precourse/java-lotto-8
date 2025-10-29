package lotto.domain;

import static lotto.common.exception.ErrorMessage.INVALID_LOTTO_NUMBER;

import java.util.Objects;
import lotto.common.exception.LottoException;

public class LottoNumber {

    private static final int MIN_LOTTO_NUMBER = 1;
    private static final int MAX_LOTTO_NUMBER = 45;

    private final Integer value;

    public LottoNumber(final Integer value) {
        validate(value);

        this.value = value;
    }

    private void validate(final Integer value) {
        if (value < MIN_LOTTO_NUMBER || value > MAX_LOTTO_NUMBER) {
            throw new LottoException(INVALID_LOTTO_NUMBER);
        }
    }

    @Override
    public final boolean equals(final Object o) {
        if (!(o instanceof final LottoNumber that)) {
            return false;
        }

        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

    @Override
    public String toString() {
        return value.toString();
    }

    public Integer getValue() {
        return value;
    }
}
