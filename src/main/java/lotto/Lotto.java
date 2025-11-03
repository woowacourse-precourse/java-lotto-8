package lotto;

import java.util.*;

import static lotto.support.Constants.*;
import static lotto.support.Messages.*;

public class Lotto {

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validateNotNull(numbers);
        validateSize(numbers);
        validateRange(numbers);
        validateDuplicates(numbers);
        this.numbers = toSortedUnmodifiable(numbers);
    }

    private void validateNotNull(List<Integer> numbers) {
        if (numbers == null) throw new IllegalArgumentException(ERR_LOTTO_SIZE);
    }

    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != LOTTO_SIZE) throw new IllegalArgumentException(ERR_LOTTO_SIZE);
    }

    private void validateRange(List<Integer> numbers) {
        for (Integer n : numbers) {
            if (n == null || n < MIN_NUMBER || n > MAX_NUMBER) {
                throw new IllegalArgumentException(ERR_RANGE);
            }
        }
    }

    private void validateDuplicates(List<Integer> numbers) {
        if (new HashSet<>(numbers).size() != numbers.size()) {
            throw new IllegalArgumentException(ERR_DUPLICATE);
        }
    }

    private List<Integer> toSortedUnmodifiable(List<Integer> numbers) {
        List<Integer> copy = new ArrayList<>(numbers);
        Collections.sort(copy);
        return Collections.unmodifiableList(copy);
    }

    public List<Integer> getNumbers() {
        return numbers;
    }
}
