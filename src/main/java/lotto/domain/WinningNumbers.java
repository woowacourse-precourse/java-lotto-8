package lotto.domain;

import static lotto.domain.Lotto.LOTTO_NUMBER_MAX;
import static lotto.domain.Lotto.LOTTO_NUMBER_MIN;
import static lotto.exception.ErrorMessageConstants.INVALID_LOTTO_RANGE;
import static lotto.exception.ErrorMessageConstants.INVALID_LOTTO_SIZE;
import static lotto.exception.ErrorMessageConstants.INVALID_LOTTO_UNIQUE;

import java.util.List;

public class WinningNumbers {

    private final List<Integer> numbers;

    private WinningNumbers(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    public static WinningNumbers from(List<Integer> numbers) {
        return new WinningNumbers(numbers);
    }

    private void validate(List<Integer> numbers) {

        for (Integer number : numbers) {

            if (number < LOTTO_NUMBER_MIN || number > LOTTO_NUMBER_MAX) {
                throw new IllegalArgumentException(INVALID_LOTTO_RANGE);
            }
        }

        if (numbers.size() != Lotto.LOTTO_NUMBER_SIZE) {
            throw new IllegalArgumentException(INVALID_LOTTO_SIZE);
        }

        if (numbers.stream().distinct().count() != numbers.size()) {
            throw new IllegalArgumentException(INVALID_LOTTO_UNIQUE);
        }
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public boolean contains(Integer number) {
        return numbers.contains(number);
    }
}
