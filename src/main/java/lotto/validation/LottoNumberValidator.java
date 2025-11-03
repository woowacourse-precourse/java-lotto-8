package lotto.validation;


import lotto.error.ErrorMessages;
import lotto.util.LottoConstants;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class LottoNumberValidator implements NumberListValidation<List<Integer>> {

    @Override
    public List<Integer> validate(List<Integer> numbers) {
        validateSize(numbers);
        validateRange(numbers);
        validateDuplication(numbers);
        return numbers;
    }

    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != LottoConstants.SIZE) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_LOTTO_NUMBER_COUNT);
        }
    }

    private void validateRange(List<Integer> numbers) {
        boolean invalid = numbers.stream()
                .anyMatch(n -> n < LottoConstants.MIN || n > LottoConstants.MAX);
        if (invalid) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_LOTTO_NUMBER_RANGE);
        }
    }

    private void validateDuplication(List<Integer> numbers) {
        Set<Integer> set = new HashSet<>(numbers);
        if (set.size() != numbers.size()) {
            throw new IllegalArgumentException(ErrorMessages.DUPLICATE_LOTTO_NUMBER);
        }
    }
}
