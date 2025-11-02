package lotto.domain;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lotto.config.LottoConfig;
import lotto.exception.ErrorMessage;

public class Lotto {
    private final List<Integer> numbers;

    private static final int LOTTO_NUMBER_COUNT = LottoConfig.LOTTO_SIZE.getValue();
    private static final int MIN_LOTTO_NUMBER = LottoConfig.MIN_NUMBER.getValue();
    private static final int MAX_LOTTO_NUMBER = LottoConfig.MAX_NUMBER.getValue();

    public Lotto(List<Integer> numbers) {
        validateLotto(numbers);

        this.numbers = numbers.stream()
                .sorted()
                .toList();
    }

    public List<Integer> getLotto() {
        return numbers;
    }

    private void validateLotto(List<Integer> numbers) {
        validateSize(numbers);
        validateRange(numbers);
        validateDuplicate(numbers);
    }

    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != Lotto.LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_LOTTO_SIZE.getMessage(Lotto.LOTTO_NUMBER_COUNT));
        }
    }

    private void validateDuplicate(List<Integer> numbers) {
        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        if (uniqueNumbers.size() != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(ErrorMessage.DUPLICATE_LOTTO_NUMBERS.getMessage());
        }
    }

    private void validateRange(List<Integer> numbers) {
        numbers.forEach(this::validateNumber);
    }

    private void validateNumber(int number) {
        if (number < MIN_LOTTO_NUMBER || number > MAX_LOTTO_NUMBER) {
            throw new IllegalArgumentException(
                    ErrorMessage.INVALID_LOTTO_NUMBER_RANGE.getMessage(number, MIN_LOTTO_NUMBER, MAX_LOTTO_NUMBER));
        }
    }
}
