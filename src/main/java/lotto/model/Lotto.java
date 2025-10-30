package lotto.model;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lotto.common.exception.ErrorMessage;

public class Lotto {

    private static final int LOTTO_SIZE = 6;
    private static final int MIN = 1;
    private static final int MAX = 45;

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.isEmpty()) {
            throw new IllegalArgumentException(ErrorMessage.NULL_LOTTO_NUMBERS.message());
        }
        if (!hasValidSize(numbers)) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_LOTTO_SIZE.message());
        }
        if (isDuplicate(numbers)) {
            throw new IllegalArgumentException(ErrorMessage.DUPLICATE_LOTTO_NUMBER.message());
        }
        if (isOutOfRange(numbers)) {
            throw new IllegalArgumentException(ErrorMessage.LOTTO_NUMBER_OUT_OF_RANGE.message());
        }
    }

    private boolean hasValidSize(List<Integer> numbers) {
        return numbers.size() == LOTTO_SIZE;
    }

    private boolean isDuplicate(List<Integer> numbers) {
        Set<Integer> numSet = new HashSet<>(numbers);
        return numSet.size() != numbers.size();
    }

    private boolean isOutOfRange(List<Integer> numbers) {
        return numbers.stream()
                .anyMatch(number -> number < MIN || number > MAX);
    }
}
