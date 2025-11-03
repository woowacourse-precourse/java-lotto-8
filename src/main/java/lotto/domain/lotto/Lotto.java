package lotto.domain.lotto;

import lotto.config.constants.ErrorMessage;
import lotto.config.constants.LottoConstants;

import java.util.HashSet;
import java.util.Set;
import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        validateSize(numbers);
        validateDuplication(numbers);
        validateRange(numbers);
    }

    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != LottoConstants.COUNT_OF_NUMBERS) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_PREFIX + ErrorMessage.ERROR_LOTTO_SIZE);
        }
    }

    private void validateDuplication(List<Integer> numbers) {
        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        if (uniqueNumbers.size() != LottoConstants.COUNT_OF_NUMBERS) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_PREFIX + ErrorMessage.ERROR_LOTTO_DUPLICATE);
        }
    }

    private void validateRange(List<Integer> numbers) {
        for (int number : numbers) {
            if (number < LottoConstants.MIN_NUMBER || number > LottoConstants.MAX_NUMBER) {
                throw new IllegalArgumentException(ErrorMessage.ERROR_PREFIX + ErrorMessage.ERROR_LOTTO_NUMBER_RANGE);
            }
        }
    }

    public List<Integer> getNumbers() {
        return numbers;
    }
}
