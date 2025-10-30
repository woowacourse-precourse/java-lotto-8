package lotto.domain;

import java.util.List;
import lotto.exception.ErrorMessage;

public class Lotto {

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
    }

    public boolean contains(int number) {
        return numbers.contains(number);
    }

    public int countMatches(Lotto winningNumber) {
        return (int) numbers.stream()
                            .filter(winningNumber::contains)
                            .count();
    }


    public List<String> getStringLotto() {
        return numbers.stream()
                      .sorted()
                      .map(String::valueOf)
                      .toList();
    }
}
