package lotto.model;

import static lotto.global.StringFormats.ERROR_LOTTO_NUMBERS_NOT_DISTINCT;
import static lotto.global.StringFormats.ERROR_LOTTO_WRONG_NUMBERS_COUNT;

import java.util.List;

public class Lotto {

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    public int countMatches(List<Integer> prizeNumbers) {
        return (int) numbers.stream()
                .filter(prizeNumbers::contains)
                .count();
    }

    public boolean contains(int bonusNumber) {
        return numbers.contains(bonusNumber);
    }

    private void validate(List<Integer> numbers) {
        validateNumbersSize(numbers);
        validateNumbersNotDuplicate(numbers);
    }

    private void validateNumbersSize(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException(ERROR_LOTTO_WRONG_NUMBERS_COUNT);
        }
    }

    private void validateNumbersNotDuplicate(List<Integer> numbers) {
        long distinctNumbersCount = numbers.stream()
                .distinct()
                .count();

        if (numbers.size() != distinctNumbersCount) {
            throw new IllegalArgumentException(ERROR_LOTTO_NUMBERS_NOT_DISTINCT);
        }
    }

    @Override
    public String toString() {
        return numbers.stream()
                .sorted()
                .toList()
                .toString();
    }
}
