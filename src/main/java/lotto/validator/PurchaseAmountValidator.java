package lotto.validator;

import lotto.model.LottoError;

public class PurchaseAmountValidator {
    private static final int LOTTO_PRICE = 1000;
    private static final int MIN_PURCHASE_AMOUNT = 1000;

    private PurchaseAmountValidator() {
    }

    public static int validate(String input) {
        int amount = parseAmount(input);
        validatePositive(amount);
        validateDivisible(amount);
        return amount;
    }

    private static int parseAmount(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw LottoError.INVALID_PURCHASE_AMOUNT_FORMAT.toException();
        }
    }

    private static void validatePositive(int amount) {
        if (amount < MIN_PURCHASE_AMOUNT) {
            throw LottoError.INVALID_PURCHASE_AMOUNT_MINIMUM.toException();
        }
    }

    private static void validateDivisible(int amount) {
        if (amount % LOTTO_PRICE != 0) {
            throw LottoError.INVALID_PURCHASE_AMOUNT_UNIT.toException();
        }
    }
}