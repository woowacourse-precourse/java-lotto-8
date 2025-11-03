package lotto.domain;

import lotto.exception.ErrorMessage;
import java.util.HashSet;
import java.util.List;

public class WinningNumbers {
    private static final int LOTTO_SIZE = 6;
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;

    private final List<Integer> numbers;

    private WinningNumbers(List<Integer> numbers) {
        this.numbers = numbers;
    }

    public static WinningNumbers from(List<Integer> numbers) {
        WinningNumbers winningNumbers = new WinningNumbers(numbers);
        winningNumbers.validateNotNull();
        winningNumbers.validateCount();
        winningNumbers.validateRange();
        winningNumbers.validateDuplicate();
        return winningNumbers;
    }

    public List<Integer> numbers() {
        return numbers;
    }

    private void validateNotNull() {
        if (numbers == null) {
            throw new IllegalArgumentException(ErrorMessage.WINNING_NUMBERS_NOT_NUMBER.message());
        }
    }

    private void validateCount() {
        if (numbers.size() != LOTTO_SIZE) {
            throw new IllegalArgumentException(ErrorMessage.WINNING_NUMBERS_INVALID_COUNT.message());
        }
    }

    private void validateRange() {
        for (Integer number : numbers) {
            if (number < MIN_NUMBER || number > MAX_NUMBER) {
                throw new IllegalArgumentException(ErrorMessage.WINNING_NUMBERS_OUT_OF_RANGE.message());
            }
        }
    }

    private void validateDuplicate() {
        if (new HashSet<>(numbers).size() != numbers.size()) {
            throw new IllegalArgumentException(ErrorMessage.WINNING_NUMBERS_DUPLICATE.message());
        }
    }
}
