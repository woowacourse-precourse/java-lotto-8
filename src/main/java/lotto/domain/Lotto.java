package lotto.domain;

import static lotto.constant.LottoConstants.LOTTO_NUMBER_COUNT;
import static lotto.constant.Message.Error.Lotto.DUPLICATE_NUMBER;
import static lotto.constant.Message.Error.Lotto.INVALID_LOTTO_NUMBER_COUNT;

import java.util.Comparator;
import java.util.List;
import java.util.Set;

public class Lotto {

    private final List<LottoNumber> numbers;

    public Lotto(List<Integer> values) {
        validateSize(values);
        validateDuplicate(values);
        this.numbers = values.stream()
                .map(LottoNumber::new)
                .sorted(Comparator.comparingInt(LottoNumber::value))
                .toList();
    }

    private void validateSize(List<Integer> values) {
        if (values.size() != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(INVALID_LOTTO_NUMBER_COUNT);
        }
    }

    private void validateDuplicate(List<Integer> values) {
        Set<Integer> unique = Set.copyOf(values);
        if (unique.size() != values.size()) {
            throw new IllegalArgumentException(DUPLICATE_NUMBER);
        }
    }

    public boolean contains(LottoNumber number) {
        return numbers.contains(number);
    }

    public int getMatchCount(Lotto other) {
        return (int) other.numbers.stream()
                .filter(this.numbers::contains)
                .count();
    }

    public List<LottoNumber> getNumbers() {
        return List.copyOf(numbers);
    }
}
