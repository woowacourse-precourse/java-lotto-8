package lotto.validator;

import static lotto.exception.LottoErrorMessage.NOT_NUMERIC_VALUE;
import static lotto.util.NumberUtil.isNumerical;

public class NumberValidator {
    public static void validateNumerical(String input) {
        boolean isNumericString = isNumerical(input);
        if (!isNumericString) {
            throw new IllegalArgumentException(NOT_NUMERIC_VALUE.getMessage());
        }
    }
}
