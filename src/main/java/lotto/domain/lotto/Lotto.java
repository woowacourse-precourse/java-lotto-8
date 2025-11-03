package lotto.domain.lotto;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Lotto {
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;
    private static final int LOTTO_SIZE = 6;
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers.stream()
                .sorted()
                .toList();
    }

    public List<Integer> getNumbers() {
        return new ArrayList<>(numbers);
    }

    private void validate(List<Integer> numbers) {
        validateNumbersCount(numbers);
        validateDuplicateNum(numbers);
        validateNumbersRange(numbers);
    }

    private void validateNumbersCount(List<Integer> numbers) {
        if (!checkNumberCount(numbers)) {
            throw new LottoError(LottoError.NOT_VALID_LOTTO_SIZE_MESSAGE, LOTTO_SIZE);
        }
    }

    private void validateDuplicateNum(List<Integer> numbers) {
        numbers = numbers.stream()
                .distinct()
                .collect(Collectors.toList());

        if (!checkNumberCount(numbers)) {
            throw new LottoError(LottoError.DUPLICATE_LOTTO_NUM_MESSAGE);
        }
    }

    private boolean checkNumberCount(List<Integer> numbers) {
        return numbers.size() == LOTTO_SIZE;
    }

    private void validateNumbersRange(List<Integer> numbers) {
        numbers.stream()
                .forEach(value -> checkNumbersRange(value));
    }

    private void checkNumbersRange(Integer number) {
        if (number < MIN_NUMBER || number > MAX_NUMBER) {
            throw new LottoError(LottoError.NOT_VALID_LOTTO_RANGE, MIN_NUMBER, MAX_NUMBER);
        }
    }
}
