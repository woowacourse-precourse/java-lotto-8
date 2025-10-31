package lotto.model;

import java.util.List;

public class SpecifiedNumber implements NumberStrategy {
    private final List<Integer> numbers;

    public SpecifiedNumber(List<Integer> numbers) {
        this.numbers = numbers;
    }

    @Override
    public List<Integer> createNumber() {
        return numbers;
    }
}
