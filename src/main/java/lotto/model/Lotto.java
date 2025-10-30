package lotto.model;

import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        this.numbers = numbers;
    }

    private List<Integer> copyAndSort() {
        return numbers.stream().sorted().toList();

    }
}
