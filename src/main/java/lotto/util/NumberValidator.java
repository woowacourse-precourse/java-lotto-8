package lotto.util;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lotto.exception.ErrorMessage;

public final class NumberValidator {

    private static final int SIZE = 6;
    private static final int MIN = 1;
    private static final int MAX = 45;

    private NumberValidator() {}

    public static void validateIssueCount(int count) {
        if (count <= 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_PURCHASE_COUNT.message());
        }
    }

    public static void validateCharge(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_PURCHASE_AMOUNT.message());
        }
        if (amount % 1_000 != 0) {
            throw new IllegalArgumentException(ErrorMessage.PURCHASE_AMOUNT_NOT_DIVISIBLE_BY_THOUSAND.message());
        }
    }

    public static void validateWinningNumbers(List<Integer> numbers) {
        validateSize(numbers);
        validateRange(numbers);
        validateDistinct(numbers);
    }

    public static void validateBonusNumber(List<Integer> winningNumbers, int bonus) {
        validateWinningNumbers(winningNumbers);
        if (bonus < MIN || bonus > MAX) {
            throw new IllegalArgumentException(ErrorMessage.WINNING_NUMBER_INVALID.message());
        }
        if (winningNumbers.contains(bonus)) {
            throw new IllegalArgumentException(ErrorMessage.BONUS_NUMBER_DUPLICATED.message());
        }
    }

    private static void validateSize(List<Integer> numbers) {
        if (numbers == null || numbers.size() != SIZE) {
            throw new IllegalArgumentException(ErrorMessage.LOTTO_SIZE_INVALID.message());
        }
    }

    private static void validateRange(List<Integer> numbers) {
        for (Integer n : numbers) {
            if (n == null || n < MIN || n > MAX) {
                throw new IllegalArgumentException(ErrorMessage.LOTTO_NUMBER_OUT_OF_RANGE.message());
            }
        }
    }

    private static void validateDistinct(List<Integer> numbers) {
        if (new HashSet<>(numbers).size() != SIZE) {
            throw new IllegalArgumentException(ErrorMessage.LOTTO_NUMBER_DUPLICATED.message());
        }
    }
}
