package lotto.validator;

import static lotto.exception.LottoErrorMessage.NOT_NUMERIC_VALUE;

import lotto.util.NumberUtil;

public class NumberValidator {
    public static void validateNumerical(String input) {
        boolean isNumericString = NumberUtil.isNumerical(input);
        if (!isNumericString) {
            throw new IllegalArgumentException(NOT_NUMERIC_VALUE.getMessage());
        }
    }
}
