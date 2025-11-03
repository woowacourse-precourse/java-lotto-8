package lotto.domain;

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

    public List<Integer> getNumbers() {
        return numbers;
    }

    public int countMatch(Lotto winningNumbers) {
        return (int) numbers.stream()
                .filter(winningNumbers.numbers::contains)
                .count();
    }

    public boolean contains(int number) {
        return numbers.contains(number);
    }
}
