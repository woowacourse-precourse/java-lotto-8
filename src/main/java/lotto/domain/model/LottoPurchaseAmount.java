package lotto.domain.model;

import lotto.util.ErrorMessage;
import lotto.util.LottoConstants;

public class LottoPurchaseAmount {
    private final long amount;

    public LottoPurchaseAmount(long amount) {
        if (amount < LottoConstants.LOTTO_PRICE_MIN) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_ZERO_AMOUNT.getMessage());
        }
        this.amount = amount;
    }

    public long value() {
        return amount;
    }

    public int divide(long price) {
        return (int) (amount / price);
    }

    public boolean isLessThan(long price) {
        return amount < price;
    }

    public boolean isNotDivisibleBy(long unit) {
        return amount % unit != 0;
    }
}
