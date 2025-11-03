package lotto.domain;

import lotto.dto.MatchCount;

import java.util.Comparator;
import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers.stream()
                .sorted(Comparator.naturalOrder())
                .toList();
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    @Override
    public String toString() {
        return numbers.toString() + "\n";
    }

    public MatchCount checkWinningMatches(WinningNumber winningNumber) {
        int count = (int) numbers.stream()
                .filter(winningNumber::containsNumber)
                .count();
        boolean isBonus = winningNumber.containsBonusNumber(numbers);

        return new MatchCount(count, isBonus);
    }
}
