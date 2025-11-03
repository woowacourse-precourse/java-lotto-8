package lotto.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lotto.domain.dto.LottoDto;

public class Lotto {

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = sortNumbers(numbers);
    }

    public int countSameNumber(List<Integer> candidateNumbers) {
        int count = 0;

        for (Integer candidate : candidateNumbers) {
            if (numbers.contains(candidate)) {
                count++;
            }
        }

        return count;
    }

    public LottoDto getNumbers() {
        return new LottoDto(List.copyOf(numbers));
    }

    private void validate(List<Integer> numbers) {
        validateSize(numbers);
        validateDuplication(numbers);
        validateRange(numbers);
    }

    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != LottoConstants.NUMBER_COUNT) {
            throw new IllegalArgumentException(String.format("로또 번호는 %d개여야 합니다.", LottoConstants.NUMBER_COUNT));
        }
    }

    private void validateDuplication(List<Integer> numbers) {
        Set<Integer> numberSet = new HashSet<>(numbers);
        if (numberSet.size() != numbers.size()) {
            throw new IllegalArgumentException("로또 번호에 중복된 번호가 없어야 합니다.");
        }
    }

    private void validateRange(List<Integer> numbers) {
        for (Integer number : numbers) {
            if (number < LottoConstants.MIN_NUMBER || number > LottoConstants.MAX_NUMBER) {
                throw new IllegalArgumentException(String.format("로또 번호는 %d이상 %d 이하여야 합니다.", LottoConstants.MIN_NUMBER,
                        LottoConstants.MAX_NUMBER));
            }
        }
    }

    private List<Integer> sortNumbers(List<Integer> numbers) {
        List<Integer> newNumbers = new ArrayList<>(numbers);
        Collections.sort(newNumbers);
        return newNumbers;
    }
}
