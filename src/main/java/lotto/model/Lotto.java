package lotto.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        this.numbers = new ArrayList<>(numbers);
        Collections.sort(this.numbers);
    }

    public List<Integer> getNumbers() {
        return new ArrayList<>(numbers);
    }

    public boolean contains(int num) {
        return numbers.contains(num);
    }

    public int matchCount(int[] winningNumbers) {
        return (int) numbers.stream()
                .filter(n -> Arrays.stream(winningNumbers).anyMatch(w -> w == n))
                .count();
    }

    @Override
    public String toString() {
        return numbers.toString();
    }
}