package lotto.util;

import lotto.constants.ErrorMessage;
import lotto.constants.LottoGameConstants;

public final class LottoValidator {

    private LottoValidator() {
    }

    public static void validatePurchaseAmountRules(int amount) {
        validateAmountIsPositive(amount);
        validateAmountIsDivisible(amount);
    }

    private static void validateAmountIsPositive(int amount) {
        if (amount <= LottoGameConstants.MIN_PURCHASE_AMOUNT) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_PREFIX + ErrorMessage.AMOUNT_NOT_POSITIVE);
        }
    }

    private static void validateAmountIsDivisible(int amount) {
        if (amount % LottoGameConstants.LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_PREFIX + ErrorMessage.AMOUNT_NOT_DIVISIBLE);
        }
    }

}