package lotto;

import lotto.constant.LottoConstants;
import lotto.constant.Message;

import java.util.HashSet;
import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        validateSize(numbers);
        validateRange(numbers);
        validateDuplicate(numbers);
    }

    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != LottoConstants.LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(Message.ERROR_INVALID_LOTTO_SIZE);
        }
    }

    private void validateRange(List<Integer> numbers) {
        if (numbers.stream()
                .anyMatch(number -> number < LottoConstants.LOTTO_MIN_NUMBER
                        || number > LottoConstants.LOTTO_MAX_NUMBER)) {
            throw new IllegalArgumentException(Message.ERROR_INVALID_LOTTO_RANGE);
        }
    }

    private void validateDuplicate(List<Integer> numbers) {
        if (new HashSet<>(numbers).size() != numbers.size()) {
            throw new IllegalArgumentException(Message.ERROR_DUPLICATE_LOTTO_NUMBER);
        }
    }

    public List<Integer> getNumbers() {
        return numbers.stream()
                .sorted()
                .toList();
    }

    public boolean contains(int number) {
        return numbers.contains(number);
    }

    public int countMatches(Lotto other) {
        return (int) numbers.stream()
                .filter(other::contains)
                .count();
    }
}
