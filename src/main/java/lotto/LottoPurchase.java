package lotto;

import static lotto.constants.LottoConstants.*;
import lotto.validator.PurchaseValidator;

public class LottoPurchase {
    private final int amount;

    public LottoPurchase(int amount) {
        PurchaseValidator.validate(amount);
        this.amount = amount;
    }

    public int getLottoCount() {
        return amount / LOTTO_PRICE;
    }

    public int getAmount() {
        return amount;
    }
}
