package lotto.domain;

import static lotto.common.constants.LottoConstant.ERROR_DUPLICATED;
import static lotto.common.constants.LottoConstant.ERROR_PREFIX;
import static lotto.common.constants.LottoConstant.ERROR_RANGE;
import static lotto.common.constants.LottoConstant.ERROR_SIZE;
import static lotto.common.constants.LottoConstant.LOTTO_MAX_NUMBER;
import static lotto.common.constants.LottoConstant.LOTTO_MIN_NUMBER;
import static lotto.common.constants.LottoConstant.LOTTO_SIZE;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validateNumberCount(numbers);
        validateNumberRange(numbers);
        validateDistinctNumbers(numbers);
        this.numbers = numbers;
    }

    private void validateNumberCount(List<Integer> numbers) {
        if (numbers.size() != LOTTO_SIZE) {
            throw new IllegalArgumentException(ERROR_PREFIX + ERROR_SIZE);
        }
    }

    private void validateNumberRange(List<Integer> numbers) {
        if (numbers.stream().anyMatch(number -> number < LOTTO_MIN_NUMBER || number > LOTTO_MAX_NUMBER)) {
            throw new IllegalArgumentException(ERROR_PREFIX + ERROR_RANGE);
        }
    }

    private void validateDistinctNumbers(List<Integer> numbers) {
        Set<Integer> distinctNumbers = new HashSet<>(numbers);

        if (distinctNumbers.size() != numbers.size()) {
            throw new IllegalArgumentException(ERROR_PREFIX + ERROR_DUPLICATED);
        }
    }
}
