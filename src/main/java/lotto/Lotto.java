package lotto;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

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

        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        if (numbers.size() != uniqueNumbers.size()) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복되지 않아야 합니다.");
        }
    }

    @Override
    public String toString() {
        return numbers.toString();
    }

    public int countMatches(int[] winningNumbers) {
        Set<Integer> numberDict = Arrays.stream(winningNumbers)
                .boxed()
                .collect(Collectors.toSet());

        return (int) numbers.stream()
                .filter(numberDict::contains)
                .count();
    }

    public boolean isMatchedBonus(int bonusNumber) {
        return numbers.contains(bonusNumber);
    }
}
