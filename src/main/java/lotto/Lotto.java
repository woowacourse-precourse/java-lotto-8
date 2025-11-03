package lotto;

import lotto.util.ErrorMessage;

import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers.stream()
                .sorted()
                .collect(Collectors.toUnmodifiableList());
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException(ErrorMessage.PREFIX + "로또 번호는 6개여야 합니다.");
        }
        Set<Integer> unique = new TreeSet<>(numbers);
        if (unique.size() != 6) {
            throw new IllegalArgumentException(ErrorMessage.PREFIX + "로또 번호는 중복될 수 없습니다.");
        }
        boolean invalidRange = numbers.stream().anyMatch(n -> n < 1 || n > 45);
        if (invalidRange) {
            throw new IllegalArgumentException(ErrorMessage.PREFIX + "로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    public List<Integer> numbers() {
        return numbers;
    }
}
