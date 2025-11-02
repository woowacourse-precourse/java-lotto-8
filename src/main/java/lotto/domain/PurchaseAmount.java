package lotto.domain;

import lotto.util.Validator;

public class PurchaseAmount {
    private static final int PRICE_OF_A_LOTTO_TICKET = 1000;
    private static final int AMOUNT_MIN_AMOUNT = 1000;
    private static final int AMOUNT_MAX_AMOUNT = Integer.MAX_VALUE;
    private final int amount; // 금액

    private PurchaseAmount(int number) {
        validateAmount(number);
        this.amount = number;

    }

    public static PurchaseAmount from(int number) {
        return new PurchaseAmount(number);
    }

    public int getLottoCount() {
        return this.amount / PRICE_OF_A_LOTTO_TICKET;
    }

    private static void validateAmount(int number) {
        Validator.validateNumberRange(number, AMOUNT_MIN_AMOUNT, AMOUNT_MAX_AMOUNT);
        Validator.validateNumberRemain(number, PRICE_OF_A_LOTTO_TICKET);
    }
}
