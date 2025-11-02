package lotto.domain;

import static lotto.constant.ErrorMessage.DUPLICATE_NUMBER;
import static lotto.constant.ErrorMessage.INVALID_LOTTO_COUNT;
import static lotto.constant.ErrorMessage.OUT_OF_RANGE_NUMBER;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lotto.constant.LottoPolicy;

public class Lotto {

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers.stream()
                .sorted()
                .toList();
    }

    public List<Integer> getNumbers() {
        return List.copyOf(numbers);
    }

    public boolean contain(int number) {
        return numbers.contains(number);
    }

    public int countMatchingNumbers(Lotto other) {
        return (int) numbers.stream()
                .filter(other.numbers::contains)
                .count();
    }

    private void validate(List<Integer> numbers) {
        validateSize(numbers);
        validateDuplicate(numbers);
        validateRange(numbers);
    }

    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != LottoPolicy.LOTTO_COUNT) {
            throw new IllegalArgumentException(INVALID_LOTTO_COUNT.getMessage(LottoPolicy.LOTTO_COUNT));
        }
    }

    private void validateDuplicate(List<Integer> numbers) {
        Set<Integer> uniqueNumber = new HashSet<>(numbers);
        if (uniqueNumber.size() != numbers.size()) {
            throw new IllegalArgumentException(DUPLICATE_NUMBER.getMessage());
        }
    }

    private void validateRange(List<Integer> numbers) {
        boolean hasOutOrRange = numbers.stream()
                .anyMatch(number -> number < LottoPolicy.MIN_NUMBER || number > LottoPolicy.MAX_NUMBER);

        if (hasOutOrRange) {
            throw new IllegalArgumentException(
                    OUT_OF_RANGE_NUMBER.getMessage(LottoPolicy.MIN_NUMBER, LottoPolicy.MAX_NUMBER));
        }
    }
}
