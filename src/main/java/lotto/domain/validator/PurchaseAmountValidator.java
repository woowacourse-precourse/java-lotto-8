package lotto.domain.validator;

import lotto.global.error.ErrorMessages;

public class PurchaseAmountValidator {
    public static final int PRICE = 1000;

    public static void validate(int purchaseAmount) {
        validateNumberRangePlus(purchaseAmount);
        validateUnitPrice(purchaseAmount);
    }

    private static void validateNumberRangePlus(int purchaseAmount) {
        if (purchaseAmount <= 0) {
            throw new IllegalArgumentException(
                    ErrorMessages.PURCHASE_AMOUNT_NUMBER_RANGE_INVALID.getMessage()
            );
        }
    }

    private static void validateUnitPrice(int purchaseAmount) {
        if (purchaseAmount % PRICE != 0) {
            throw new IllegalArgumentException(
                    ErrorMessages.PURCHASE_AMOUNT_UNIT_INVALID.getMessage()
            );
        }
    }

}
