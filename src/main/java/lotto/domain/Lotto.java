package lotto.domain;

import static lotto.common.exception.ErrorMessage.DUPLICATE_LOTTO_NUMBER;
import static lotto.common.exception.ErrorMessage.INVALID_LOTTO_NUMBER_COUNT;

import java.util.List;
import lotto.common.exception.LottoException;

public class Lotto {

    private static final int LOTTO_NUMBER_COUNT = 6;

    private final List<LottoNumber> numbers;

    public Lotto(final List<Integer> numbers) {
        validateSize(numbers);
        validateDuplicate(numbers);

        this.numbers = numbers.stream()
                .map(LottoNumber::new)
                .toList();
    }

    private void validateSize(final List<Integer> numbers) {
        if (numbers.size() != LOTTO_NUMBER_COUNT) {
            throw new LottoException(INVALID_LOTTO_NUMBER_COUNT);
        }
    }

    private void validateDuplicate(final List<Integer> numbers) {
        final long distinctCount = numbers.stream()
                .distinct()
                .count();

        if (numbers.size() != distinctCount) {
            throw new LottoException(DUPLICATE_LOTTO_NUMBER);
        }
    }

    @Override
    public String toString() {
        return numbers.toString();
    }

    public List<LottoNumber> getNumbers() {
        return numbers;
    }
}
