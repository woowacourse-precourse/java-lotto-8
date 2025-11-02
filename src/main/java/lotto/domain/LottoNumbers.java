package lotto.domain;

import java.util.HashSet;
import java.util.List;
import lotto.error.ErrorMessage;

import static lotto.common.LottoConstants.*;

public class LottoNumbers {
    private final List<Integer> numbers;

    public LottoNumbers(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        validateSize(numbers);
        validateRange(numbers);
        validateDuplication(numbers);
    }

    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_LOTTO_SIZE.message());
        }
    }

    private void validateRange(List<Integer> numbers) {
        boolean hasInvalidNumber = numbers.stream()
                .anyMatch(this::isOutOfRange);

        if (hasInvalidNumber) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_LOTTO_RANGE.message());
        }
    }

    private boolean isOutOfRange(int number) {
        return number < LOTTO_NUMBER_MIN
                || number > LOTTO_NUMBER_MAX;
    }

    private void validateDuplication(List<Integer> numbers) {
        if (hasDuplication(numbers)) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_LOTTO_DUPLICATE.message());
        }
    }

    public List<Integer> getNumbers() {
        return List.copyOf(numbers);
    }


    private boolean hasDuplication(List<Integer> numbers) {
        return new HashSet<>(numbers).size() != numbers.size();
    }

    public boolean hasNumber(int number) {
        return numbers.contains(number);
    }

}
