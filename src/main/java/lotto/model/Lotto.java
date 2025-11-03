package lotto.model;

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
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    // TODO: 추가 기능 구현
    private void validateDuplication(List<Integer> numbers) {
        Set<Integer> removeDuplication = new HashSet<>(numbers);
        if (removeDuplication.size() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
    }
    public List<Integer> getNumbers() {
        return numbers.stream()
                .sorted()
                .toList();
    }

    public int matchNumber(List<Integer> winningNumber) {
        int count = 0;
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
