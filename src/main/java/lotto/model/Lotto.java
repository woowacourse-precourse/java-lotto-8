package lotto.model;

import java.util.List;
import lotto.util.InputValidator;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        InputValidator.validateCount(numbers, "로또 번호는 6개여야 합니다.");
        InputValidator.validateDuplicate(numbers, "로또 번호는 중복될 수 없습니다.");
    }

    public List<Integer> getNumbers() {
        return numbers;
    }
}
