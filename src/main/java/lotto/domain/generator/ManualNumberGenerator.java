package lotto.domain.generator;

import java.util.List;

public class ManualNumberGenerator implements NumberGenerator {
    private final List<Integer> numbers;

    public ManualNumberGenerator(List<Integer> numbers) {
        this.numbers = List.copyOf(numbers);
    }

    @Override
    public List<Integer> generate() {
        return numbers;
    }
}