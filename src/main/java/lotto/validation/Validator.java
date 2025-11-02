package lotto.validation;

import lotto.util.ExceptionMessage;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Validator {

    public void validatePurchaseAmount(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(ExceptionMessage.INVALID_PURCHASE_AMOUNT.get());
        }
        if (!input.matches("\\d+")) {
            throw new IllegalArgumentException(ExceptionMessage.INVALID_PURCHASE_AMOUNT.get());
        }

        int amount = Integer.parseInt(input);
        if (amount <= 0) {
            throw new IllegalArgumentException(ExceptionMessage.NEGATIVE_OR_ZERO_AMOUNT.get());
        }
        if (amount % 1000 != 0) {
            throw new IllegalArgumentException(ExceptionMessage.NOT_DIVISIBLE_BY_THOUSAND.get());
        }
    }

    public void validateWinningNumbers(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            throw new IllegalArgumentException(ExceptionMessage.INVALID_WINNING_NUMBERS.get());
        }
        if (numbers.size() != 6) {
            throw new IllegalArgumentException(ExceptionMessage.INVALID_WINNING_NUMBERS_SIZE.get());
        }

        validateRange(numbers);
        validateDuplicates(numbers);
    }

    public void validateBonusNumber(int bonus, List<Integer> winningNumbers) {
        if (bonus < 1 || bonus > 45) {
            throw new IllegalArgumentException(ExceptionMessage.BONUS_OUT_OF_RANGE.get());
        }
        if (winningNumbers.contains(bonus)) {
            throw new IllegalArgumentException(ExceptionMessage.BONUS_DUPLICATE.get());
        }
    }

    private void validateRange(List<Integer> numbers) {
        for (int number : numbers) {
            if (number < 1 || number > 45) {
                throw new IllegalArgumentException(ExceptionMessage.OUT_OF_RANGE_NUMBER.get());
            }
        }
    }

    private void validateDuplicates(List<Integer> numbers) {
        Set<Integer> set = new HashSet<>(numbers);
        if (set.size() != numbers.size()) {
            throw new IllegalArgumentException(ExceptionMessage.DUPLICATE_NUMBERS.get());
        }
    }
}
