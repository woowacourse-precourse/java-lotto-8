package lotto.domain;

import java.util.List;
import lotto.exception.ErrorMessage;

public class Lotto {

    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;
    private final static int LOTTO_NUMBER_COUNT = 6;

    private final List<Integer> numbers;

    public Lotto(List<Integer> lotto) {
        validate(lotto);
        this.numbers = lotto.stream()
                            .sorted()
                            .toList();
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(
                ErrorMessage.INVALID_LOTTO_NUMBER_COUNT.getMessage());
        }

        if (numbers.stream().distinct().count() != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(ErrorMessage.DUPLICATED_LOTTO_NUMBER.getMessage());
        }

        if (numbers.stream().anyMatch(number -> number < MIN_NUMBER || number > MAX_NUMBER)) {
            throw new IllegalArgumentException(
                ErrorMessage.INVALID_LOTTO_NUMBER_RANGE.getMessage());
        }
    }

    public int countMatches(Lotto winningNumber) {
        return (int) numbers.stream()
                            .filter(winningNumber::contains)
                            .count();
    }

    public boolean contains(int number) {
        return numbers.contains(number);
    }


    public List<String> toStringList() {
        return numbers.stream()
                      .sorted()
                      .map(String::valueOf)
                      .toList();
    }
}
