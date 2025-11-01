package lotto.domain;

import static lotto.util.CollectionUtil.toSet;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import lotto.exception.InvalidLottoSizeException;

public class Lotto {

    public static final int LOTTO_SIZE = 6;

    private final Set<LottoNumber> numbers;

    public Lotto(List<LottoNumber> input) {
        Set<LottoNumber> numbers = toSet(input);
        validate(numbers);
        this.numbers = numbers;
    }

    public List<LottoNumber> getNumbers() {
        return List.copyOf(this.numbers);
    }

    public boolean contains(LottoNumber bonusNumber) {
        return this.numbers.contains(bonusNumber);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Lotto lotto = (Lotto) o;
        return Objects.equals(numbers, lotto.numbers);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(numbers);
    }

    private void validate(Set<LottoNumber> numbers) {
        if (numbers.size() != LOTTO_SIZE) {
            throw new InvalidLottoSizeException("lotto size must be " + LOTTO_SIZE);
        }
    }

    public int countMatches(Lotto lotto) {
        Set<LottoNumber> intersection = new HashSet<>(this.numbers);
        intersection.retainAll(lotto.numbers);  // 교집합
        return intersection.size();
    }
}
