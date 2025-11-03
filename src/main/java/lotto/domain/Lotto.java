package lotto.domain;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lotto.dto.LottoDto;
import lotto.util.ExceptionMessages;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = sortNumbers(numbers);
    }

    private void validate(List<Integer> numbers) {
        checkNumbersSize(numbers);
        checkUniqueNumbers(numbers);
    }

    private List<Integer> sortNumbers(List<Integer> numbers) {
        List<Integer> sortedNumbers = new ArrayList<>(numbers);
        Collections.sort(sortedNumbers);
        return sortedNumbers;
    }

    private void checkNumbersSize(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException(ExceptionMessages.WRONG_LOTTO_NUMBERS_SIZE.get());
        }
    }

    private void checkUniqueNumbers(List<Integer> numbers) {
        Set<Integer> set = new HashSet<>(numbers);
        if (set.size() != numbers.size()) {
            throw new IllegalArgumentException(ExceptionMessages.DUPLICATED_NUMBERS.get());
        }
    }

    public LottoDto toDto() {
        return new LottoDto(this.numbers);
    }

    public List<Integer> getNumbers() {
        return numbers;
    }
}
