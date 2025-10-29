package validator;

import constant.Constant;

public class Validator {

    private static final int LOTTO_PRICE = 1000;

    public static void validatorPurchaseAmount(int amount) {
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(Constant.ErrorConstants.PURCHASE_THOUSAND_ERROR);
        }
    }
}
