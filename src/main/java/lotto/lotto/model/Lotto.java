package lotto.lotto.model;

import lotto.lotto.validate.LottoValidate;

import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        LottoValidate.validateNumberSize(numbers);
        LottoValidate.validateRangeNumber(numbers);
        LottoValidate.validateDuplicateNumber(numbers);
        this.numbers = numbers;
    }

    public List<Integer> getNumbers() {
        return numbers;
    }
}
