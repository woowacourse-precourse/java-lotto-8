package lotto.domain;

import java.util.ArrayList;
import java.util.Comparator;
import lotto.exception.LottoError;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.List;

public class Lotto {
    private static final int LOTTO_NUMBER_MIN = 1;
    private static final int LOTTO_NUMBER_MAX = 45;
    private static final int LOTTO_NUMBER_SIZE = 6;


    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = List.copyOf(numbers);
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    private void validate(List<Integer> numbers) {
        validateNumbersNotNull(numbers);
        validateNumbersCollectionValueNotNull(numbers);
        validateNumbersSizeIsSix(numbers);
        validateNumbersRangeOneToFortyFive(numbers);
        validateNumbersNotDuplicated(numbers);
        validateNumbersInNaturalOrder(numbers);
    }

    private static void validateNumbersNotNull(List<Integer> numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException(LottoError.LOTTO_NUMBER_NULL_INVALID.getMessage());
        }
    }

    private static void validateNumbersCollectionValueNotNull(List<Integer> numbers) {
        boolean hasNullNumber = numbers.stream().anyMatch(Objects::isNull);
        if (hasNullNumber) {
            throw new IllegalArgumentException(LottoError.LOTTO_COLLECTION_VALUE_NULL_INVALID.getMessage());
        }
    }

    private static void validateNumbersSizeIsSix(List<Integer> numbers) {
        if (numbers.size() != LOTTO_NUMBER_SIZE) {
            throw new IllegalArgumentException(LottoError.LOTTO_NUMBER_SIZE_INVALID.getMessage());
        }
    }

    private static void validateNumbersRangeOneToFortyFive(List<Integer> numbers) {
        boolean hasOutOfRangeNumber = numbers.stream()
                .anyMatch(number -> number < LOTTO_NUMBER_MIN || number > LOTTO_NUMBER_MAX);
        if (hasOutOfRangeNumber) {
            throw new IllegalArgumentException(LottoError.LOTTO_NUMBER_RANGE_INVALID.getMessage());
        }
    }

    private static void validateNumbersNotDuplicated(List<Integer> numbers) {
        Set<Integer> uniqueNumbers = new HashSet<>();
        for (Integer number : numbers) {
            if (!uniqueNumbers.add(number)) {
                throw new IllegalArgumentException(LottoError.LOTTO_NUMBER_DUPLICATED.getMessage());
            }
        }
    }

    private static void validateNumbersInNaturalOrder(List<Integer> numbers) {
        List<Integer> sorted = new ArrayList<>(numbers);
        sorted.sort(Comparator.naturalOrder());
        if (!numbers.equals(sorted)) {
            throw new IllegalArgumentException(LottoError.LOTTO_NUMBER_NOT_IN_NATURAL_ORDER.getMessage());
        }
    }
}
