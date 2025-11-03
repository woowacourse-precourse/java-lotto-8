package lotto.model;

import java.util.List;
import lotto.global.Validator;

public class Lotto {

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    public int countMatches(List<Integer> prizeNumbers) {
        return (int) numbers.stream()
                .filter(prizeNumbers::contains)
                .count();
    }

    public boolean contains(int bonusNumber) {
        return numbers.contains(bonusNumber);
    }

    private void validate(List<Integer> numbers) {
        Validator.validateLottoNumbersSize(numbers);
        Validator.validateLottoNumbersNotDuplicate(numbers);
    }

    @Override
    public String toString() {
        return numbers.stream()
                .sorted()
                .toList()
                .toString();
    }
}
