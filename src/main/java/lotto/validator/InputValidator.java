package lotto.validator;

import lotto.domain.LottoConfig;

public class InputValidator {

    private static final String ERROR_NOT_NUMERIC = "[ERROR] 입력값이 숫자가 아닙니다.";
    private static final String ERROR_NOT_DIVISIBLE = "[ERROR] 구입 금액은 1,000원 단위여야 합니다.";
    private static final String ERROR_LESS_THAN_MINIMUM = "[ERROR] 최소 구입 금액은 1,000원입니다.";

    public int validatePurchaseAmount(String input) {
        int amount = validateIsNumeric(input);
        validateIsDivisibleByPrice(amount);
        validateIsAboveMinimum(amount);
        return amount;
    }

    private int validateIsNumeric(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_NOT_NUMERIC);
        }
    }

    private void validateIsDivisibleByPrice(int amount) {
        if (amount % LottoConfig.LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ERROR_NOT_DIVISIBLE);
        }
    }

    private void validateIsAboveMinimum(int amount) {
        if (amount < LottoConfig.LOTTO_PRICE) {
            throw new IllegalArgumentException(ERROR_LESS_THAN_MINIMUM);
        }
    }
}