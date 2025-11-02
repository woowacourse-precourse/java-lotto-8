package lotto.utils;

import lotto.LottoError;

import static lotto.domain.LottoRule.LOTTO_PRICE;

public class AmountValidator {

    private AmountValidator() {}

    public static void validate(int amount) {
        validatePositive(amount);
        validateUnit(amount);
    }

    private static void validatePositive(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(LottoError.INVALID_AMOUNT.getMessage());
        }
    }

    private static void validateUnit(int amount) {
        if (amount % LOTTO_PRICE.getValue() != 0) {
            throw new IllegalArgumentException(LottoError.INDIVISIBLE_AMOUNT.getMessage());
        }
    }
}
