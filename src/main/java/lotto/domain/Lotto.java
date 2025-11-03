package lotto.domain;

import static lotto.constants.ErrorMessage.DUPLICATE_LOTTO_NUMBERS;
import static lotto.constants.ErrorMessage.INVALID_LOTTO_COUNT;
import static lotto.constants.ErrorMessage.INVALID_LOTTO_RANGE;
import static lotto.constants.LottoNumbers.COUNT;
import static lotto.constants.LottoNumbers.MAX_NUMBER;
import static lotto.constants.LottoNumbers.MIN_NUMBER;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = new ArrayList<>(numbers);
        Collections.sort(this.numbers);
    }

    public boolean contains(int number) {
        return numbers.contains(number);
    }

    public int countMatches(Lotto lotto) {
        return (int) this.numbers.stream()
                .filter(lotto::contains)
                .count();
    }

    public List<Integer> getNumbers() {
        return new ArrayList<>(numbers);
    }

    private void validate(List<Integer> numbers) {
        validateNumbersCount(numbers);
        validateDuplicateNumbers(numbers);
        validateNumbersRange(numbers);
    }

    private void validateNumbersCount(List<Integer> numbers) {
        if (numbers.size() != COUNT) {
            throw new IllegalArgumentException(INVALID_LOTTO_COUNT);
        }
    }

    private void validateDuplicateNumbers(List<Integer> numbers) {
        Set<Integer> countNumbers = new HashSet<>(numbers);
        if (countNumbers.size() != numbers.size()) {
            throw new IllegalArgumentException(DUPLICATE_LOTTO_NUMBERS);
        }
    }

    private void validateNumbersRange(List<Integer> numbers) {
        boolean hasInvalidNumber = numbers.stream()
                .anyMatch(number -> number > MAX_NUMBER || number < MIN_NUMBER);

        if (hasInvalidNumber) {
            throw new IllegalArgumentException(INVALID_LOTTO_RANGE);
        }
    }
}
