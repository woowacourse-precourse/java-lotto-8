package lotto.domain;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import lotto.exception.ErrorCode;

public class Lotto {

    private static final int MINIMUM_LOTTO_NUMBER = 1;
    private static final int MAXIMUM_LOTTO_NUMBER = 45;
    private static final int LOTTO_NUMBER_COUNT = 6;

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        validateLottoNumberCount(numbers);
        validateLottoNumbersInRange(numbers);
        validateUniqueLottoNumbers(numbers);
    }

    private void validateLottoNumberCount(List<Integer> numbers) {
        if (numbers.size() != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(ErrorCode.INVALID_LOTTO_NUMBER_COUNT.getMessage());
        }
    }

    private void validateLottoNumbersInRange(List<Integer> numbers) {
        boolean isValid = numbers.stream()
                .allMatch(number -> MINIMUM_LOTTO_NUMBER <= number && number <= MAXIMUM_LOTTO_NUMBER);

        if (!isValid) {
            throw new IllegalArgumentException(ErrorCode.LOTTO_NUMBER_NOT_IN_RANGE.getMessage());
        }
    }

    private void validateUniqueLottoNumbers(List<Integer> numbers) {
        Set<Integer> distinctNumbers = new HashSet<>(numbers);
        if (distinctNumbers.size() != numbers.size()) {
            throw new IllegalArgumentException(ErrorCode.DUPLICATED_LOTTO_NUMBERS.getMessage());
        }
    }

    public int compare(Lotto other) {
        return Math.toIntExact(numbers.stream()
                .filter(other::contains)
                .count());
    }

    public boolean contains(int number) {
        return numbers.contains(number);
    }

    @Override
    public String toString() {
        return "[" +
                numbers.stream()
                        .sorted()
                        .map(String::valueOf)
                        .collect(Collectors.joining(", "))
                + "]";
    }
}
