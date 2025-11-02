package lotto.domain;

import lotto.support.NumberRules;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(final List<Integer> numbers) {
        validate(numbers);
        List<Integer> copy = new ArrayList<>(numbers);
        Collections.sort(copy);
        this.numbers = Collections.unmodifiableList(copy);
    }

    private void validate(final List<Integer> numbers) {
        NumberRules.validateSize(numbers);
        NumberRules.validateNoDuplicates(numbers);
        NumberRules.validateRange(numbers);
    }

    public List<Integer> getNumbers() {
        return numbers;
    }
}
