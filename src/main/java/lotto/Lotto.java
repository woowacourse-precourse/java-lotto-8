package lotto;

import lotto.io.constant.ErrorMessage;

import java.util.HashSet;
import java.util.List;

import static lotto.io.constant.ErrorMessage.NUMBERS_COUNT_ERROR;
import static lotto.io.constant.ErrorMessage.NUMBER_DUPLICATED_ERROR;

public class Lotto {

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException(NUMBERS_COUNT_ERROR.getMessage());
        }
        if (isNumbersDuplicated(numbers))
            throw new IllegalArgumentException(NUMBER_DUPLICATED_ERROR.getMessage());
    }

    private boolean isNumbersDuplicated(List<Integer> numbers) {
        return new HashSet<>(numbers).size() != numbers.size();
    }

    public List<Integer> getNumbers() {
        return numbers;
    }
}
