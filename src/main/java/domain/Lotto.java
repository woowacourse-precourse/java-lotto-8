package domain;

import java.util.HashSet;
import java.util.List;

import constant.Constant;

public class Lotto {
    private static final int SIZE = 6;
    private static final int MIN = 1, MAX = 45;

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != SIZE || numbers == null) {
            throw new IllegalArgumentException(Constant.ErrorConstants.INVALID_LOTTO_NUMBER_COUNT_ERROR);
        }
        if (new HashSet<>(numbers).size() != SIZE) {
            throw new IllegalArgumentException(Constant.ErrorConstants.ERROR_DUPLICATE_LOTTO_NUMBER);
        }
        for(int n : numbers) {
            if (n < MIN || n > MAX) {
                throw new IllegalArgumentException(Constant.ErrorConstants.NUMBER_RANGE_ERROR);
            }
        }
    }

    public List<Integer> getNumbers() {
        return numbers;
    }
}
