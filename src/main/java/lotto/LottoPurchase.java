package lotto;

import static lotto.constants.LottoConstants.*;
import static lotto.constants.ErrorMessage.*;

public class LottoPurchase {
    private final int amount;

    public LottoPurchase(int amount) {
        validate(amount);
        this.amount = amount;
    }

    private void validate(int amount) {
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(INVALID_PURCHASE_AMOUNT);
        }
    }

    public int getLottoCount() {
        return amount / LOTTO_PRICE;
    }

    public int getAmount() {
        return amount;
    }
}
