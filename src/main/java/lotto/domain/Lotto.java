package lotto.domain;

import java.util.List;

import static lotto.domain.LottoConstants.LOTTO_LAST_NUMBER;
import static lotto.domain.LottoConstants.LOTTO_START_NUMBER;
import static lotto.validation.Validation.*;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        validateNumbersInRange(numbers, LOTTO_START_NUMBER, LOTTO_LAST_NUMBER);
        validateListSize(numbers);
        validateDuplicate(numbers);
    }

    public Integer matchCount(Lotto lotto) {
        return (int) numbers.stream()
                .filter(lotto::contains)
                .count();
    }

    public boolean contains(Integer number) {
        return numbers.contains(number);
    }

    public List<Integer> getNumbers() {
        return numbers;
    }
}