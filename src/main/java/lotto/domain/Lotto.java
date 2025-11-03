package lotto.domain;

import static lotto.exception.ErrorMessageConstants.INVALID_LOTTO_RANGE;
import static lotto.exception.ErrorMessageConstants.INVALID_LOTTO_SIZE;
import static lotto.exception.ErrorMessageConstants.INVALID_LOTTO_UNIQUE;

import java.util.List;
import java.util.stream.Collectors;

public class Lotto {

    public static final int LOTTO_NUMBER_SIZE = 6;
    public static final int LOTTO_NUMBER_MIN = 1;
    public static final int LOTTO_NUMBER_MAX = 45;

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    public static Lotto of(List<Integer> numbers) {
        return new Lotto(numbers);
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != LOTTO_NUMBER_SIZE) {
            throw new IllegalArgumentException(INVALID_LOTTO_SIZE);
        }

        for (Integer number : numbers) {
            if (number < LOTTO_NUMBER_MIN || number > LOTTO_NUMBER_MAX) {
                throw new IllegalArgumentException(INVALID_LOTTO_RANGE);
            }
        }

        if (numbers.stream().distinct().count() != numbers.size()) {
            throw new IllegalArgumentException(INVALID_LOTTO_UNIQUE);
        }
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public boolean contains(Integer number) {
        return numbers.contains(number);
    }

    public String toString() {

        return "[" + numbers.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(", ")) + "]";
    }
}
