package lotto.util;

import static lotto.exception.ErrorMessageConstants.INVALID_WINNING_NUMBERS;

public class NumbersInputValidator {

    public static void validate(String[] numbers) {
        for (String number : numbers) {

            if (!number.matches("\\d+")) {
                throw new IllegalArgumentException(INVALID_WINNING_NUMBERS);
            }
        }
    }
}
