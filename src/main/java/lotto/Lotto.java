package lotto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lotto {
    private static final String ERROR_PREFIX = "[ERROR]";
    private static final int LOTTO_SIZE = 6;
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = toSortedUnmodifiable(numbers);
    }

    private void validate(List<Integer> numbers) {
        if (numbers == null || numbers.size() != LOTTO_SIZE) {
            throw new IllegalArgumentException(ERROR_PREFIX + " 로또 번호는 6개여야 합니다.");
        }

        for (int n : numbers) {
            if (n < MIN_NUMBER || n > MAX_NUMBER) {
                throw new IllegalArgumentException(ERROR_PREFIX + " 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
            }
        }

        Set<Integer> unique = new HashSet<>(numbers);
        if (unique.size() != numbers.size()) {
            throw new IllegalArgumentException(ERROR_PREFIX + " 로또 번호는 중복될 수 없습니다.");
        }
    }

    private List<Integer> toSortedUnmodifiable(List<Integer> input) {
        List<Integer> copy = new ArrayList<>(input);
        Collections.sort(copy);
        return List.copyOf(copy);
    }

    public List<Integer> numbers() {
        return numbers;
    }
}
