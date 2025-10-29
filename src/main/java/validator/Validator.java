package validator;

import constant.Constant;

public class Validator {

    private static final int LOTTO_PRICE = 1000;

    public static void validatePurchaseAmount(int amount) {
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(Constant.ErrorConstants.PURCHASE_THOUSAND_ERROR);
        }
        if (amount <= 0) {
            throw new IllegalArgumentException(Constant.ErrorConstants.PURCHASE_AMOUNT_MIN_ERROR);
        }
    }
}
