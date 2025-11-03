package lotto.model;

import static lotto.constants.LottoConstant.LOTTO_NUMBER_COUNT;
import static lotto.exception.LottoErrorMessage.INVALID_LOTTO_SIZE;

import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    public List<Integer> getNumbers() {
        return this.numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(INVALID_LOTTO_SIZE.getMessage());
        }
    }

    public void sort() {
        numbers.sort(Integer::compareTo);
    }
}
