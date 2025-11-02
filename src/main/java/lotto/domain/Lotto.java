package lotto.domain;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lotto.exception.ErrorMessage;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        validateUniqueness(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public boolean contains(int number) {
        return numbers.contains(number);
    }

    private void validateUniqueness(List<Integer> winningNumber) {
        Set<Integer> winningNumberSet = new HashSet<>(winningNumber);

        if (winningNumberSet.size() != 6) {
            throw new IllegalArgumentException(ErrorMessage.NUMBER_UNIQUENESS_ERROR.toString());
        }
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();

        builder.append("[");

        for (int number : numbers) {
            builder.append(number);
            builder.append(", ");
        }

        builder.delete(builder.length() - 2, builder.length());
        builder.append("]");

        return builder.toString();
    }
}
