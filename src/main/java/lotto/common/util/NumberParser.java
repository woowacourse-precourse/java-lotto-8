package lotto.common.util;

import static lotto.common.constants.ErrorMessage.ERROR_INPUT_BLANK;
import static lotto.common.constants.ErrorMessage.ERROR_INPUT_INTEGER_OVERFLOW;
import static lotto.common.constants.ErrorMessage.ERROR_INPUT_NOT_INTEGER;
import static lotto.common.constants.ErrorMessage.ERROR_INPUT_NULL;
import static lotto.common.constants.LottoConstant.DELIMITER;
import static lotto.common.exception.ExceptionFactory.illegalArgumentException;

import java.util.ArrayList;
import java.util.List;

public final class NumberParser {

    private NumberParser() {
    }

    public static int parseInt(String number) {
        validateNotNull(number);
        String token = number.trim();
        return validateTokenAndParse(token);
    }

    public static List<Integer> parseNumbers(String numbers) {
        validateNotNull(numbers);
        String[] parts = numbers.split(DELIMITER, -1);

        return trimAndParse(parts);
    }

    private static void validateNotNull(String numbers) {
        if (numbers == null) {
            throw illegalArgumentException(ERROR_INPUT_NULL);
        }
    }

    private static List<Integer> trimAndParse(String[] parts) {
        List<Integer> result = new ArrayList<>();
        for (String part : parts) {
            String token = part.trim();
            int number = validateTokenAndParse(token);
            result.add(number);
        }

        return List.copyOf(result);
    }

    private static int validateTokenAndParse(String token) {
        if (token.isEmpty()) {
            throw illegalArgumentException(ERROR_INPUT_BLANK);
        }

        if (!isNumeric(token)) {
            throw illegalArgumentException(ERROR_INPUT_NOT_INTEGER);
        }

        try {
            return Integer.parseInt(token);
        } catch (NumberFormatException ex) {
            throw illegalArgumentException(ERROR_INPUT_INTEGER_OVERFLOW);
        }
    }

    private static boolean isNumeric(String token) {
        return token.chars().allMatch(Character::isDigit);
    }
}
