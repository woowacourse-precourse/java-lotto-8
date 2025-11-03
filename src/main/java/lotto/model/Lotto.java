package lotto.model;

import static lotto.model.Constants.LOTTO_LIMIT_COUNT;
import static lotto.model.Constants.ZERO;
import static lotto.model.ErrorMessage.NUMBER_NOT_DUPLICATE;
import static lotto.model.ErrorMessage.NUMBER_ONLY_SIX;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        validateDuplication(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != LOTTO_LIMIT_COUNT) {
            throw new IllegalArgumentException(NUMBER_ONLY_SIX);
        }
    }

    // TODO: 추가 기능 구현
    private void validateDuplication(List<Integer> numbers) {
        Set<Integer> removeDuplication = new HashSet<>(numbers);
        if (removeDuplication.size() != numbers.size()) {
            throw new IllegalArgumentException(NUMBER_NOT_DUPLICATE);
        }
    }

    public List<Integer> getNumbers() {
        return numbers.stream()
                .sorted()
                .toList();
    }

    public int matchNumber(List<Integer> winningNumber) {
        int count = ZERO;
        for (Integer number : numbers) {
            if (winningNumber.contains(number)) {
                count++;
            }
        }

        return count;
    }

    public boolean includeBonusNumber(int bonusNumber) {
        return numbers.contains(bonusNumber);
    }
}
