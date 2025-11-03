package lotto.validator;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lotto.model.LottoError;

public class LottoNumberValidator {
    private static final int LOTTO_NUMBER_MIN = 1;
    private static final int LOTTO_NUMBER_MAX = 45;
    private static final int LOTTO_NUMBER_COUNT = 6;

    private LottoNumberValidator() {
    }

    public static void validate(List<Integer> numbers) {
        validateSize(numbers);
        validateRange(numbers);
        validateDuplicates(numbers);
    }

    private static void validateSize(List<Integer> numbers) {
        if (numbers.size() != LOTTO_NUMBER_COUNT) {
            throw LottoError.INVALID_LOTTO_NUMBER_SIZE.toException();
        }
    }

    private static void validateRange(List<Integer> numbers) {
        for (int number : numbers) {
            validateNumberRange(number);
        }
    }

    private static void validateNumberRange(int number) {
        if (number < LOTTO_NUMBER_MIN || number > LOTTO_NUMBER_MAX) {
            throw LottoError.INVALID_LOTTO_NUMBER_RANGE.toException();
        }
    }

    private static void validateDuplicates(List<Integer> numbers) {
        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        if (uniqueNumbers.size() != numbers.size()) {
            throw LottoError.INVALID_LOTTO_NUMBER_DUPLICATE.toException();
        }
    }
}
