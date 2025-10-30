package lotto.domain;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import lotto.domain.numberpicker.NumberPicker;

public class MockNumberPicker implements NumberPicker {

    private final AtomicInteger index;
    private final List<List<Integer>> generatedNumbers;

    public MockNumberPicker(List<List<Integer>> generatedNumbers) {
        this.index = new AtomicInteger(0);
        this.generatedNumbers = generatedNumbers;
    }

    @Override
    public List<Integer> pickUniqueNumbersInRange(int startInclusive, int endInclusive, int count) {
        return generatedNumbers.get(index.getAndIncrement());
    }
}
