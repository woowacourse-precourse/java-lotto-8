package lotto.domain;


import lotto.exception.LottoError;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.List;

public class Lotto {
    private static final int LOTTO_NUMBER_MIN = 1;
    private static final int LOTTO_NUMBER_MAX = 45;
    private static final int LOTTO_NUMBER_SIZE = 6;


    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = toSortedNumbersInAscendingOrder(numbers);
    }

    public Lotto(Lotto lotto) {
        this(lotto.getNumbers());
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    boolean isMatchedNumbersWith(int number) {
        return numbers.contains(number);
    }

    boolean isMatchedNumbersWith(BonusNumber bonusNumber) {
        return isMatchedNumbersWith(bonusNumber.getNumber());
    }

    public int countMatchedNumbersWith(List<Integer> otherNumbers) {
        return (int) numbers.stream()
                .filter(otherNumbers::contains)
                .count();
    }

    public int countMatchedNumbersWith(Lotto otherLotto) {
        return countMatchedNumbersWith(otherLotto.getNumbers());
    }

    private List<Integer> toSortedNumbersInAscendingOrder(List<Integer> numbers) {
        List<Integer> sorted = new ArrayList<>(numbers);
        sorted.sort(Comparator.naturalOrder());
        return List.copyOf(sorted);
    }

    private void validate(List<Integer> numbers) {
        validateNumbersNotNull(numbers);
        validateNumbersSizeIsSix(numbers);
        validateNumbersRangeOneToFortyFive(numbers);
        validateNumbersNotDuplicated(numbers);
    }

    private void validateNumbersNotNull(List<Integer> numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException(LottoError.LOTTO_NUMBER_NULL_INVALID.getMessage());
        }
    }

    private void validateNumbersSizeIsSix(List<Integer> numbers) {
        if (numbers.size() != LOTTO_NUMBER_SIZE) {
            throw new IllegalArgumentException(LottoError.LOTTO_NUMBER_SIZE_INVALID.getMessage());
        }
    }

    private void validateNumbersRangeOneToFortyFive(List<Integer> numbers) {
        boolean hasOutOfRangeNumber = numbers.stream()
                .anyMatch(number -> number < LOTTO_NUMBER_MIN || number > LOTTO_NUMBER_MAX);
        if (hasOutOfRangeNumber) {
            throw new IllegalArgumentException(LottoError.LOTTO_NUMBER_RANGE_INVALID.getMessage());
        }
    }

    private void validateNumbersNotDuplicated(List<Integer> numbers) {
        Set<Integer> uniqueNumbers = new HashSet<>();
        for (Integer number : numbers) {
            if (!uniqueNumbers.add(number)) {
                throw new IllegalArgumentException(LottoError.LOTTO_NUMBER_DUPLICATED.getMessage());
            }
        }
    }
}
