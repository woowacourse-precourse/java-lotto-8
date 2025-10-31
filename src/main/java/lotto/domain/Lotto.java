package lotto.domain;

import java.util.List;
import java.util.stream.Collectors;

import static lotto.LottoError.*;
import static lotto.domain.LottoRule.*;

public class Lotto {

    private final List<Integer> numbers;

    private Lotto(List<Integer> numbers) {
        this.numbers = numbers;
    }

    public static Lotto of(List<Integer> numbers) {
        validate(numbers);
        return new Lotto(numbers);
    }

    @Override
    public String toString() {
        return numbers.stream()
                .sorted()
                .map(String::valueOf)
                .collect(Collectors.joining(", ", "[", "]"));
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public boolean contains(int number) {
        return numbers.contains(number);
    }

    private static void validate(List<Integer> numbers) {
        validateCount(numbers);
        validateRange(numbers);
        validateDuplication(numbers);
    }

    private static void validateCount(List<Integer> numbers) {
        if (numbers.size() != NUMBER_COUNT_LIMIT.getValue()) {
            throw new IllegalArgumentException(INVALID_COUNT.format(NUMBER_COUNT_LIMIT.getValue()));
        }
    }

    private static void validateDuplication(List<Integer> numbers) {
        long distinctCount = numbers.stream()
                .distinct()
                .count();

        if (distinctCount != numbers.size()) {
            throw new IllegalArgumentException(DUPLICATED_NUMBER.getMessage());
        }
    }

    private static void validateRange(List<Integer> numbers) {

        boolean hasInvalid = numbers.stream()
                .anyMatch(num -> num < MIN_NUMBER.getValue() || num > MAX_NUMBER.getValue());

        if (hasInvalid) {
            throw new IllegalArgumentException(OUT_OF_RANGE.format(MIN_NUMBER.getValue(), MAX_NUMBER.getValue()));
        }
    }
}
