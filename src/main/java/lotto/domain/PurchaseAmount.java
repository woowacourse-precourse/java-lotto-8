package lotto.domain;

import lotto.util.Validator;
import lotto.util.ErrorMessage;

public class PurchaseAmount {
    private final int amount;

    private PurchaseAmount(int number) {
        validate(number);
        this.amount = number;
    }

    public static PurchaseAmount from(int number) {
        return new PurchaseAmount(number);
    }

    public int getAmount() {
        return this.amount;
    }

    public int getLottoCount() {
        return this.amount / LottoConfig.LOTTO_PRICE;
    }

    private static void validate(int number) {
        Validator.validateNumberRange(
            number,
            LottoConfig.MIN_LOTTO_NUMBER,
            LottoConfig.MAX_LOTTO_AMOUNT,
            ErrorMessage.PURCHASE_AMOUNT_INVALID.getMessage(LottoConfig.LOTTO_PRICE)
        );
        Validator.validateDivisible(
            number,
            LottoConfig.LOTTO_PRICE,
            ErrorMessage.PURCHASE_AMOUNT_INVALID.getMessage(LottoConfig.LOTTO_PRICE)
        );
    }
}
