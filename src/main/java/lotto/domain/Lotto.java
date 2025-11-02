package lotto.domain;

import java.util.List;

public class Lotto {
    private final LottoNumbers numbers;

    public Lotto(List<Integer> numbers) {
        this.numbers = new LottoNumbers(numbers);
    }

    public boolean contains(int number) {
        return numbers.contains(number);
    }

    public int matchCountWith(LottoNumbers otherNumbers) {
        return numbers.countMatches(otherNumbers);
    }

    @Override
    public String toString() {
        return numbers.toString();
    }
}
