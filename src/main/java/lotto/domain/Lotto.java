package lotto.domain;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lotto.exception.LottoException;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException(LottoException.LOTTO_NUMBER_SIZE);
        }
        checkDuplicate(numbers);
    }

    private void checkDuplicate(List<Integer> numbers){
        Set<Integer> numSets = new HashSet<>(numbers);
        if(numSets.size() != 6){
            throw new IllegalArgumentException(LottoException.LOTTO_NUMBER_DUPLICATE);
        }
    }

    // TODO: 추가 기능 구현
    public List<Integer> getNumbers() {
        return List.copyOf(numbers);
    }
}
