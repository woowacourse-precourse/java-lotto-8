package lotto.domain;

import static lotto.global.ValidateMessage.INVALID_DUPLICATE_NUMBER;
import static lotto.global.ValidateMessage.INVALID_NOT_NULL;
import static lotto.global.ValidateMessage.INVALID_NUMBER_COUNT;
import static lotto.global.ValidateMessage.INVALID_NUMBER_RANGE;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;

public class Lotto {

    public static final int LOTTO_NUMBER_COUNT = 6;
    public static final int MIN_LOTTO_NUMBER = 1;
    public static final int MAX_LOTTO_NUMBER = 45;
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = List.copyOf(numbers);
    }

    public int matchCount(Lotto otherLotto) {
        int count = 0;
        for (int number : numbers) {
            if (otherLotto.contains(number)) {
                count++;
            }
        }
        return count;
    }

    public boolean contains(int number) {
        return numbers.contains(number);
    }

    private void validate(List<Integer> numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException(INVALID_NOT_NULL.toString());
        }
        if (numbers.size() != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(INVALID_NUMBER_COUNT.toString());
        }
        validateNoDuplicates(numbers);
        validateNumberRange(numbers);
    }

    private void validateNumberRange(List<Integer> number) {
        if (number.stream().anyMatch(n -> n < MIN_LOTTO_NUMBER || n > MAX_LOTTO_NUMBER)) {
            throw new IllegalArgumentException(INVALID_NUMBER_RANGE.toString());
        }
    }

    private void validateNoDuplicates(List<Integer> number) {
        HashSet<Integer> numbers = new HashSet<>(number);
        if (numbers.size() != number.size()) {
            throw new IllegalArgumentException(INVALID_DUPLICATE_NUMBER.toString());
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Lotto lotto = (Lotto) o;
        return Objects.equals(numbers, lotto.numbers);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(numbers);
    }

    @Override
    public String toString() {
        return numbers.toString();
    }
}
