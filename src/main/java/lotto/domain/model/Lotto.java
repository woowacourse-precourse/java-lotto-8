package lotto.domain.model;

import java.util.Collections;
import java.util.List;
import java.util.Set;

import lotto.util.ErrorMessage;
import lotto.util.LottoConstants;

public class Lotto {

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers.stream()
                .sorted()
                .toList();
    }

    private void validate(List<Integer> numbers) {
        if (numbers == null || numbers.size() != LottoConstants.LOTTO_NUMBER_SIZE) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_LOTTO_NUMBER_COUNT.getMessage());
        }
        if (!isAllInRange(numbers)) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_LOTTO_NUMBER_OUT_OF_RANGE.getMessage());
        }
        if (hasDuplicate(numbers)) {
            throw new IllegalArgumentException(ErrorMessage.DUPLICATE_LOTTO_NUMBER.getMessage());
        }
    }

    private boolean isAllInRange(List<Integer> numbers) {
        return numbers.stream()
                .allMatch(n -> n >= LottoConstants.LOTTO_MIN_NUMBER && n <= LottoConstants.LOTTO_MAX_NUMBER);
    }

    private boolean hasDuplicate(List<Integer> numbers) {
        return Set.copyOf(numbers).size() != numbers.size();
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public boolean contains(int number) {
        return numbers.contains(number);
    }
}