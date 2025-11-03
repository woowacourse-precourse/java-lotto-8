package lotto.domain;

import lotto.util.Validator;
import lotto.util.ErrorMessage;

public class PurchaseAmount {
    private static final int PRICE_OF_A_LOTTO_TICKET = 1000;
    private static final int MIN_AMOUNT = 1000;
    private static final int MAX_AMOUNT = Integer.MAX_VALUE;
    private final int amount; // 금액

    private PurchaseAmount(int number) {
        validate(number);
        this.amount = number;
    }

    public static PurchaseAmount from(int number) {
        return new PurchaseAmount(number);
    }

    public int getLottoCount() {
        return this.amount / PRICE_OF_A_LOTTO_TICKET;
    }

    private static void validate(int number) {
        Validator.validateNumberRange(
            number,
            MIN_AMOUNT,
            MAX_AMOUNT,
            ErrorMessage.PURCHASE_AMOUNT_INVALID.getMessage(PRICE_OF_A_LOTTO_TICKET)
        );
        Validator.validateDivisible(
            number,
            PRICE_OF_A_LOTTO_TICKET,
            ErrorMessage.PURCHASE_AMOUNT_INVALID.getMessage(PRICE_OF_A_LOTTO_TICKET)
        );
    }
}
