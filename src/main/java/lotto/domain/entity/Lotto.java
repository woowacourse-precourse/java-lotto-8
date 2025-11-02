package lotto.domain.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import lotto.exception.ErrorMessage;

public class Lotto {

    private static final int LOTTO_SIZE = 6;
    private static final int MIN = 1;
    private static final int MAX = 45;

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = toSortedUnmodifiable(numbers);
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException(ErrorMessage.LOTTO_NULL.toString());
        }
        if (numbers.size() != LOTTO_SIZE) {
            throw new IllegalArgumentException(ErrorMessage.LOTTO_SIZE_INVALID.toString());
        }
        if (hasOutOfRange(numbers)) {
            throw new IllegalArgumentException(ErrorMessage.LOTTO_RANGE_INVALID.toString());
        }
        if (hasDuplicate(numbers)) {
            throw new IllegalArgumentException(ErrorMessage.LOTTO_DUPLICATED.toString());
        }
    }

    private boolean hasOutOfRange(List<Integer> numbers) {
        for (Integer number : numbers) {
            if (number == null || number < MIN || MAX < number) return true;
        }
        return false;
    }

    private boolean hasDuplicate(List<Integer> numbers) {
        return new HashSet<>(numbers).size() != numbers.size();
    }

    private List<Integer> toSortedUnmodifiable(List<Integer> numbers) {
        List<Integer> copy = new ArrayList<>(numbers);
        Collections.sort(copy);
        return Collections.unmodifiableList(copy);
    }
}
