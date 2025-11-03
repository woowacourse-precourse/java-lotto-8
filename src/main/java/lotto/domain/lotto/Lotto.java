package lotto.domain.lotto;

import static lotto.constant.ErrorMessage.DUPLICATE_LOTTO_NUMBER;
import static lotto.constant.ErrorMessage.INVALID_LOTTO_COUNT;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lotto.domain.number.Number;

public class Lotto {
    private final List<Number> numbers;

    public Lotto(List<Integer> numbers) {
        List<Number> domainNumbers = numbers.stream()
            .map(Number::new)
            .toList();
        validate(domainNumbers);
        this.numbers = domainNumbers;
    }

    private void validate(List<Number> numbers) {
        if (numbers.size() != LottoAttribute.COUNT.getValue()) {
            throw new IllegalArgumentException(INVALID_LOTTO_COUNT);
        }
        Set<Number> uniqueNumbers = new HashSet<>(numbers);
        if (uniqueNumbers.size() != numbers.size()) {
            throw new IllegalArgumentException(DUPLICATE_LOTTO_NUMBER);
        }
    }

    public List<Number> getNumbers() {
        return Collections.unmodifiableList(this.numbers);
    }

    public int matchCount(List<Number> otherNumbers) {
        long matchCount = otherNumbers.stream()
            .filter(numbers::contains)
            .count();
        return (int) matchCount;
    }

    public boolean contains(Number bonusNumber) {
        return numbers.contains(bonusNumber);
    }
}
