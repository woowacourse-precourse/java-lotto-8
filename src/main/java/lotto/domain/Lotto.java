package lotto.domain;

import java.util.List;

public class Lotto {
    private final LottoNumbers numbers;

    public Lotto(List<Integer> numbers) {
        this.numbers = new LottoNumbers(numbers);
    }

    public List<Integer> getNumbers() {
        return numbers.getNumbers();
    }
}
