package lotto.domain;

import static lotto.common.exception.ErrorMessage.INSUFFICIENT_MONEY;
import static lotto.common.exception.ErrorMessage.INVALID_MONEY_UNIT;

import java.util.Objects;
import lotto.common.exception.LottoException;

public class Money {

    public static final int MIN_LOTTO_PRICE = 1000;

    private final Integer value;

    public Money(final Integer value) {
        validate(value);

        this.value = value;
    }

    private void validate(final Integer value) {
        if (value < MIN_LOTTO_PRICE) {
            throw new LottoException(INSUFFICIENT_MONEY);
        }
        if (value % MIN_LOTTO_PRICE != 0) {
            throw new LottoException(INVALID_MONEY_UNIT);
        }
    }

    @Override
    public final boolean equals(final Object o) {
        if (!(o instanceof final Money money)) {
            return false;
        }

        return Objects.equals(value, money.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

    public Integer getValue() {
        return value;
    }
}
