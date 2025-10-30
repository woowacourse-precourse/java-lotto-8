package lotto.validation;

import lotto.exception.LottoError;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class LottoNumbersValidator {
    private static final int LOTTO_NUMBER_SIZE = 6;
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;

    private LottoNumbersValidator(List<Integer> numbers) {
    }

    public static void validate(List<Integer> numbers) {
        validateNumbersNotNull(numbers);
        validateNumbersSizeIsSix(numbers);
        validateNumbersRangeOneToFortyFive(numbers);
        validateNumbersNotDuplicated(numbers);
    }

    private static void validateNumbersNotNull(List<Integer> numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException(LottoError.INVALID_LOTTO_NULL.message());
        }
    }

    private static void validateNumbersSizeIsSix(List<Integer> numbers) {
        if (numbers.size() != LOTTO_NUMBER_SIZE) {
            throw new IllegalArgumentException(LottoError.INVALID_LOTTO_SIZE.message());
        }
    }

    private static void validateNumbersRangeOneToFortyFive(List<Integer> numbers) {
        boolean hasOutOfRangeNumber = numbers.stream()
                .anyMatch(number -> number < MIN_NUMBER || number > MAX_NUMBER);
        if (hasOutOfRangeNumber) {
            throw new IllegalArgumentException(LottoError.INVALID_LOTTO_RANGE.message());
        }
    }

    private static void validateNumbersNotDuplicated(List<Integer> numbers) {
        Set<Integer> uniqueNumbers = new HashSet<>();
        for (Integer number : numbers) {
            if (uniqueNumbers.contains(number)) {
                throw new IllegalArgumentException(LottoError.DUPLICATED_LOTTO_NUMBER.message());
            }
            uniqueNumbers.add(number);
        }
    }
}
