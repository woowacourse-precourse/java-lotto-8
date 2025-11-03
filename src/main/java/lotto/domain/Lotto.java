package lotto.domain;

import lotto.dto.MatchCount;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;

import static lotto.enums.ErrorMessages.WINNING_NUMBER_NOT_DUPLICATE;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers.stream()
                .sorted(Comparator.naturalOrder())
                .toList();
    }

    private void validate(List<Integer> numbers) {
        HashSet<Integer> set = new HashSet<>(numbers);
        if (numbers.size() != 6 || set.size() != 6) {
            throw new IllegalArgumentException(WINNING_NUMBER_NOT_DUPLICATE.getMessage());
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
