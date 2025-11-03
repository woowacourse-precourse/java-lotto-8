package lotto.domain.model;

import lotto.util.ErrorMessage;
import lotto.util.LottoConstants;

public class LottoPurchaseAmount {
    private final long amount;

    public LottoPurchaseAmount(long amount) {
        validate(amount);
        this.amount = amount;
    }

    private void validate(long amount) {
        if (amount <= LottoConstants.LOTTO_PRICE_MIN) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_ZERO_AMOUNT.getMessage());
        }
        if (amount <= LottoConstants.ONE_LOTTO_PRICE) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_PURCHASE_MINIMUM.getMessage());
        }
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
