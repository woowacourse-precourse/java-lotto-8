package lotto.domain.lotto;

import lotto.interfaces.adapter.outbound.ErrorMessages;

import java.util.HashSet;
import java.util.List;

public class Lotto {
    private static final int LOTTO_SIZE = 6;
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        rangeWithinValidate(numbers);
        duplicateNumbersValidate(numbers);
        this.numbers = sorted(numbers);
    }

    public List<Integer> value() {
        return numbers;
    }

    public boolean contains(int number) {
        return numbers.contains(number);
    }

    public int calculateIncludeMatchesCount(Lotto other) {
        return (int) other.numbers.stream()
                .filter(this::contains)
                .count();
    }

    private List<Integer> sorted(List<Integer> numbers) {
        return numbers.stream()
                .sorted()
                .toList();
    }

    private void rangeWithinValidate(List<Integer> numbers) {
        if (numbers.size() != LOTTO_SIZE) {
            throw new IllegalArgumentException(ErrorMessages.LOTTO_NUMBERS_LENGTH_MESSAGE.formatObject());
        }
    }

    private void duplicateNumbersValidate(List<Integer> numbers) {
        int exceptedDuplicateNumbers = new HashSet<>(numbers).size();
        if (exceptedDuplicateNumbers != LOTTO_SIZE) {
            throw new IllegalArgumentException(ErrorMessages.LOTTO_NUMBERS_DUPLICATE_MESSAGE.formatObject());
        }
    }

}
