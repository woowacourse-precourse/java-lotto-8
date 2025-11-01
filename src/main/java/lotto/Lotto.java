package lotto;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lotto.domain.LottoPolicy;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        validateNumberCount(numbers);
        validateNumberRange(numbers);
        validateDuplicateNumber(numbers);
    }

    private void validateNumberRange(List<Integer> numbers) {
        if (hasOutOfRange(numbers)) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    private boolean hasOutOfRange(List<Integer> numbers) {
        for (Integer number : numbers) {
            if (number < LottoPolicy.MIN_NUMBER || LottoPolicy.MAX_NUMBER < number) {
                return true;
            }
        }
        return false;
    }

    private void validateDuplicateNumber(List<Integer> numbers) {
        if (hasDuplicates(numbers)) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
    }

    private boolean hasDuplicates(List<Integer> numbers) {
        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        return uniqueNumbers.size() != numbers.size();
    }

    private void validateNumberCount(List<Integer> numbers) {
        if (numbers.size() != LottoPolicy.LOTTO_SIZE) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    public boolean contains(int bonus) {
        for (Integer number : numbers) {
            if (number == bonus) {
                return true;
            }
        }
        return false;
    }
}
