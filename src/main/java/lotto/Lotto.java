package lotto;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lotto {
    private static final int LOTTO_SIZE = 6;
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = List.copyOf(numbers);
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != LOTTO_SIZE) {
            throw new IllegalArgumentException("로또 번호는 6개여야 합니다");
        }

        Set<Integer> unique = new HashSet<>(numbers);
        if (unique.size() != LOTTO_SIZE) {
            throw new IllegalArgumentException("중복된 숫자는 허용되지 않습니다");
        }

        boolean outOfRange = numbers.stream()
            .anyMatch(n -> n < MIN_NUMBER || n > MAX_NUMBER);
        if (outOfRange) {
            throw new IllegalArgumentException("로또 번호는 1부터 45 사이여야 합니다");
        }
    }

    public List<Integer> getNumbers() {
        return numbers;
    }
}
