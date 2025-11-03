package lotto.model;

import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    // TODO: 추가 기능 구현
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
