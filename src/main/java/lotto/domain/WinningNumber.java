package lotto.domain;

import java.util.Collections;
import java.util.List;
import lotto.common.ErrorMessage;
import lotto.common.LottoConstants;

public class WinningNumber {
    private static final int WINNING_NUMBER_COUNT = 6;

    private final List<Integer> numbers;

    public WinningNumber(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        validateWinningNumberCount(numbers);
        validateWinningNumberRange(numbers);
        validateDuplicatedNumber(numbers);
    }

    private void validateWinningNumberCount(List<Integer> numbers) {
        if (numbers.size() != WINNING_NUMBER_COUNT) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_WINNING_NUMBER_COUNT.getMessage());
        }
    }

    private void validateWinningNumberRange(List<Integer> numbers) {
        if (numbers.stream().anyMatch(
                number -> number < LottoConstants.LOTTO_MIN_NUMBER || number > LottoConstants.LOTTO_MAX_NUMBER)) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_WINNING_NUMBER_RANGE.getMessage());
        }
    }

    private void validateDuplicatedNumber(List<Integer> numbers) {
        if (numbers.stream().distinct().count() != WINNING_NUMBER_COUNT) {
            throw new IllegalArgumentException(ErrorMessage.DUPLICATED_LOTTO_NUMBER.getMessage());
        }
    }

    public List<Integer> getNumbers() {
        return Collections.unmodifiableList(numbers);
    }

    public boolean contains(int number) {
        return numbers.contains(number);
    }
}
