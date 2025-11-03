package lotto.domain.model;

import lotto.constants.ErrorMessages;

import java.util.*;

import static lotto.constants.LottoConstants.*;

public class Lotto {

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = getSortAndImmutableNumbers(numbers);
    }

    private void validate(List<Integer> numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException(ErrorMessages.NULL_NUMBERS);
        }
        if (numbers.size() != SIZE) {
            throw new IllegalArgumentException(ErrorMessages.SIZE_INVALID);
        }
        if (numbers.stream().anyMatch(n -> n < MIN || n > MAX)) {
            throw new IllegalArgumentException(ErrorMessages.RANGE_INVALID);
        }
        if (new HashSet<>(numbers).size() != numbers.size()) {
            throw new IllegalArgumentException(ErrorMessages.DUPLICATED);
        }
    }

    private List<Integer> getSortAndImmutableNumbers(List<Integer> numbers) {
        List<Integer> copy = new ArrayList<>(numbers);
        Collections.sort(copy);
        return Collections.unmodifiableList(copy);
    }

    public List<Integer> getNumbers() {
        return numbers;
    }
}
