package lotto.domain;

import java.util.ArrayList;
import lotto.exception.ErrorMessage;

import java.util.Collections;
import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        List<Integer> copy = new ArrayList<>(numbers);
        Collections.sort(copy);
        this.numbers = Collections.unmodifiableList(copy);
    }

    private void validate(List<Integer> numbers) {
        validateSize(numbers);
        validateRange(numbers);
        validateDuplicate(numbers);
    }

    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_LOTTO_SIZE.getErrorMessage());
        }
    }

    private void validateRange(List<Integer> numbers) {
        for (Integer number : numbers) {
            if (number < 1 || number > 45) {
                throw new IllegalArgumentException(ErrorMessage.NUMBER_NOT_IN_VALID_RANGE.getErrorMessage());
            }
        }
    }

    private void validateDuplicate(List<Integer> numbers) {
        if (numbers.stream().distinct().count() != 6) {
            throw new IllegalArgumentException(ErrorMessage.DUPLICATE_IS_NOT_ALLOWED.getErrorMessage());
        }
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public int getMatchCount(Lotto other) {
        return (int) numbers.stream()
                .filter(number -> other.getNumbers().contains(number))
                .count();
    }

    public boolean hasBonus(BonusNumber bonusNumber) {
        return numbers.contains(bonusNumber.getNumber());
    }
}
