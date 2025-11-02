package lotto.domain;

import lotto.valid.error.ErrorMessage;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        Collections.sort(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        validateCount(numbers);
        validateRange(numbers);
        validateNoDuplicate(numbers);
    }

    private void validateCount(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw ErrorMessage.INVALID_NUMBER_COUNT.exception();
        }
    }

    private void validateRange(List<Integer> numbers) {
        for (int n : numbers) {
            if (n < 1 || n > 45) {
                throw ErrorMessage.INVALID_NUMBER_RANGE.exception();
            }
        }
    }

    private void validateNoDuplicate(List<Integer> numbers) {
        Set<Integer> set = new HashSet<>(numbers);
        if (set.size() != numbers.size()) {
            throw ErrorMessage.DUPLICATE_NUMBER.exception();
        }
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    // 몇 개의 숫자가 일치하는지 (다른 로또와 비교)
    public int countMatch(Lotto other) {
        int count = 0;
        for (int n : numbers) {
            if (other.numbers.contains(n)) {
                count += 1;
            }
        }
        return count;
    }

    // 특정 숫자를 포함하는지 (보너스 번호 일치 판별 용도)
    public boolean contains(int number) {
        return numbers.contains(number);
    }
}