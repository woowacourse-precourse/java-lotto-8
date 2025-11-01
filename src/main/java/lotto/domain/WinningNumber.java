package lotto.domain;

import java.util.List;
import lotto.common.ErrorMessage;

public class WinningNumber {
    private static final int WINNING_NUMBER_COUNT = 6;

    private final List<Integer> numbers;

    public WinningNumber(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        validateWinningNumberCount(numbers);
    }

    private void validateWinningNumberCount(List<Integer> numbers) {
        if (numbers.size() != WINNING_NUMBER_COUNT) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_WINNING_NUMBER_COUNT.getMessage());
        }
    }
}
