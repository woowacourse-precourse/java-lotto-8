package lotto.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lotto.dto.LottoDTO;
import lotto.util.ErrorMessages;

public class Lotto {

    private static final int MINIMUM_LOTTO_BOUNDARY = 1;
    private static final int MAXIMUM_LOTTO_BOUNDARY = 45;
    private static final int LOTTO_NUMBER_COUNT = 6;

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);

        List<Integer> sortCopy = new ArrayList<>(numbers);
        Collections.sort(sortCopy);
        this.numbers = sortCopy;

    }

    public boolean contains(int number) {
        return numbers.contains(number);
    }

    public int countMatch(Lotto otherLotto) {
        return (int) this.numbers.stream()
                .filter(otherLotto::contains)
                .count();
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public LottoDTO toDto() {
        return new LottoDTO(numbers);
    }

    private void validate(List<Integer> numbers) {
        validateSize(numbers);
        validateDuplicates(numbers);
        validateRange(numbers);
    }

    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(
                    ErrorMessages.LOTTO_INVALID_COUNT.getFormattedErrorMessage(LOTTO_NUMBER_COUNT)
            );
        }
    }

    private void validateDuplicates(List<Integer> numbers) {
        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        if (uniqueNumbers.size() != numbers.size()) {
            throw new IllegalArgumentException(
                    ErrorMessages.LOTTO_HAS_DUPLICATES.getErrorMessage()
            );
        }
    }

    private void validateRange(List<Integer> numbers) {
        boolean isOutRange = numbers.stream()
                .anyMatch(number -> number < MINIMUM_LOTTO_BOUNDARY || number > MAXIMUM_LOTTO_BOUNDARY);

        if (isOutRange) {
            throw new IllegalArgumentException(
                    ErrorMessages.LOTTO_OUT_OF_RANGE.getFormattedErrorMessage(MINIMUM_LOTTO_BOUNDARY,
                            MAXIMUM_LOTTO_BOUNDARY)
            );
        }

    }
}
