package lotto.model;

import lotto.global.ErrorMessage;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = sortNumbers(numbers);
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException(ErrorMessage.of("당첨 번호 리스트가 null일 수 없습니다."));
        }
        if (numbers.size() != 6) {
            throw new IllegalArgumentException(ErrorMessage.of("로또 번호는 6개가 필요합니다."));
        }
        if (numbers.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException(ErrorMessage.of("로또 번호에 null이 포함될 수 없습니다."));
        }
        if (new HashSet<>(numbers).size() != 6) {
            throw new IllegalArgumentException(ErrorMessage.of("로또 번호는 중복이 되면 안됩니다."));
        }

        for (int number : numbers) {
            if (number < 1 || number > 45)
                throw new IllegalArgumentException(ErrorMessage.of("로또 번호는 1 이상 45 이하의 숫자만 가능합니다."));
        }
    }

    private List<Integer> sortNumbers(List<Integer> numbers) {
        return numbers.stream()
                .sorted()
                .collect(Collectors.toList());
    }
}
