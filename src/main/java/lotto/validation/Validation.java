package lotto.validation;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

import static lotto.model.LottoConstants.LEAST_PAY_AMOUNT;
import static lotto.model.LottoConstants.LOTTO_LENGTH;
import static lotto.validation.ErrorMessage.*;

public class Validation {

    public static void validateStringToInteger(String string) {
        if ( string.isBlank() || !string.chars().allMatch(Character::isDigit)) {
            throw new IllegalArgumentException(STRING_TO_INTEGER_ERROR.getMessage());
        }
    }

    public static void validateMultipleNumber(int dividend, int divisor) {
        if (dividend < divisor || dividend % divisor != 0) {
            throw new IllegalArgumentException(String.format(MULTIPLE_NUMBER_ERROR.getMessage(), divisor));
        }
    }

    public static void validatePayAmount(int amount) {
        validateMultipleNumber(amount, LEAST_PAY_AMOUNT.getNumber());
    }

    public static void validateStringToListInteger(String string) {
        if (string.isBlank()) {
            throw new IllegalArgumentException(STRING_TO_INTEGER_ERROR.getMessage());
        }
        List<String> list = Arrays.asList(string.split(","));
        for (String str : list) {
            validateStringToInteger(str);
        }
    }

    public static void validateNumbersInRange(List<Integer> numbers, int startInclusive, int endInclusive) {
        for (int number : numbers) {
            validateNumberInRange(number, startInclusive, endInclusive);
        }
    }

    public static void validateNumberInRange(int number, int startInclusive, int endInclusive) {
        if (number < startInclusive || number > endInclusive) {
            throw new IllegalArgumentException(String.format(NUMBER_IN_RANGE_ERROR.getMessage(),startInclusive, endInclusive));
        }
    }

    public static void validateListSize(List<Integer> list) {
        if (list.size() != LOTTO_LENGTH.getNumber()) {
            throw new IllegalArgumentException(String.format(LENGTH_ERROR.getMessage(), LOTTO_LENGTH.getNumber()));
        }
    }

    public static void validateDuplicate(List<Integer> list) {
        HashSet<Integer> set = new HashSet<>(list);
        if (list.size() != set.size()) {
            throw new IllegalArgumentException(DUPLICATION_LIST_ERROR.getMessage());
        }
    }
}