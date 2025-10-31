package lotto.domain.amount;

import static lotto.domain.amount.BuyAmountErrorMessage.INVALID_LOTTO_BUY_AMOUNT;
import static lotto.domain.amount.BuyAmountErrorMessage.NOT_DIVIDED_LOTTO_UNIT_PRICE;
import static lotto.domain.amount.BuyAmountRole.*;
import static lotto.domain.lotto.LottoRole.LOTTO_UNIT_PRICE;

public class BuyAmount {

    private final int amount;

    public BuyAmount(int amount) {
        validate(amount);
        this.amount = amount;
    }

    private void validate(int amount) {
        validateBuyAmount(amount);
        validateDivisionAmount(amount);
    }

    private void validateBuyAmount(int amount) {
        if (amount < MIN_BUY_AMOUNT.get() || amount > MAX_BUY_AMOUNT.get()) {
            throw new IllegalArgumentException(INVALID_LOTTO_BUY_AMOUNT.getMessage());
        }
    }

    private void validateDivisionAmount(int amount) {
        if (amount % LOTTO_UNIT_PRICE.get() != REMAIN_VALUE.get()) {
            throw new IllegalArgumentException(NOT_DIVIDED_LOTTO_UNIT_PRICE.getMessage());
        }
    }

    public int getAmount() {
        return amount;
    }

    public int buyLottoCount() {
        return this.amount / LOTTO_UNIT_PRICE.get();
    }
}
