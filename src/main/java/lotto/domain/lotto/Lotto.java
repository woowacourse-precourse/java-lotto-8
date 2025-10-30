package lotto.domain.lotto;

import lotto.interfaces.adapter.outbound.ErrorMessages;

import java.util.HashSet;
import java.util.List;

public class Lotto {
    private static final int LOTTO_SIZE = 6;
    private static final int LOTTO_NUMBER_MIN = 1;
    private static final int LOTTO_NUMBER_MAX = 45;
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        rangeWithinValidate(numbers);
        duplicateNumbersValidate(numbers);
        outOfRangeValidate(numbers);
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

    private void outOfRangeValidate(List<Integer> numbers) {
        if (numbers.stream().anyMatch(this::isOutOfRange)) {
            throw new IllegalArgumentException(ErrorMessages.LOTTO_NUMBER_OUT_OF_RANGE.formatObject());
        }
    }

    private boolean isOutOfRange(Integer number) {
        return number < LOTTO_NUMBER_MIN || number > LOTTO_NUMBER_MAX;
    }

}
