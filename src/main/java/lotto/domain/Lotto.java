package lotto.domain;

import java.util.Collections;
import java.util.List;
import lotto.util.Constants;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = Collections.unmodifiableList(numbers.stream().sorted().toList());
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != Constants.LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(Constants.ERROR_INVALID_LOTTO_NUMBER_COUNT);
        }
        if (hasDuplicateNumbers(numbers)) {
            throw new IllegalArgumentException(Constants.ERROR_DUPLICATE_LOTTO_NUMBERS);
        }

        for (Integer number : numbers) {
            if (number < Constants.MIN_LOTTO_NUMBER || number > Constants.MAX_LOTTO_NUMBER) {
                throw new IllegalArgumentException(Constants.ERROR_INVALID_LOTTO_NUMBER_RANGE);
            }
        }
    }

    private boolean hasDuplicateNumbers(List<Integer> numbers) {
        return numbers.stream().distinct().count() != numbers.size();
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public int countMatchingNumbers(Lotto winningLotto) {
        return (int) numbers.stream()
            .filter(winningLotto.getNumbers()::contains)
            .count();
    }

    public boolean containsBonusNumber(int bonusNumber) {
        return numbers.contains(bonusNumber);
    }

    @Override
    public String toString() {
        return numbers.toString();
    }

}
