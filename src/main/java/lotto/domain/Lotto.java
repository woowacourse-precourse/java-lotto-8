package lotto.domain;

import java.util.*;
import java.util.HashSet;
import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validateSize(numbers);
        validateDuplicate(numbers);
        validateRange(numbers);
        this.numbers = numbers;
    }

    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("로또 번호는 6개여야 합니다.");
        }
    }

    private void validateDuplicate(List<Integer> numbers) {
        Set<Integer> unique = new HashSet<>(numbers);
        if (unique.size() != numbers.size()) {
            throw new IllegalArgumentException("로또 번호는 중복된 숫자가 불가능합니다.");
        }
    }

    private void validateRange(List<Integer> numbers) {
        numbers.stream()
                .forEach(i -> {
                    if (i < 1 || i > 45) {
                        throw new IllegalArgumentException("로또 번호는 1부터 45까지의 숫자만 가능합니다");
                    }
                });
    }


    public long countMatchNumbers(List<Integer> renderNumber) {
        return numbers.stream()
                .filter(i -> renderNumber.contains(i))
                .count();
    }


}
