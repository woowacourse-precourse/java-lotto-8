package lotto.model;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        this.numbers = numbers;
    }

    public List<Integer> sort() {
        return numbers.stream()
                      .sorted()
                      .toList();

    }

    public Set<Integer> toSet() {
        return new HashSet<>(sort());
    }

    @Override
    public String toString() {
        return sort().toString();
    }
}
