package lotto;

import java.util.*;
import java.util.stream.Collectors;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = Collections.unmodifiableList(
                numbers.stream().sorted().collect(Collectors.toList())
        );
    }

    private void validate(List<Integer> numbers) {
        if (numbers == null || numbers.size() != 6)
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        Set<Integer> set = new HashSet<>(numbers);
        if (set.size() != 6)
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        for (Integer n : numbers) {
            if (n == null || n < 1 || n > 45)
                throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    public List<Integer> getNumbers() { return numbers; }

    @Override public String toString() { return numbers.toString(); }
}