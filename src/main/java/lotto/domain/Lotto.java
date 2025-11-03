package lotto.domain;

import java.util.List;
import java.util.Set;
import lotto.validator.LottoValidator;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        LottoValidator.validateLottoNumbers(numbers);
        this.numbers = numbers;
    }

    public int countSameNumbers(Set<Integer> numbers) {
        int count = 0;

        for (int number : this.numbers) {
            if (numbers.contains(number)) {
                count++;
            }
        }

        return count;
    }

    public boolean isBonusNumberContains(int number) {
        return numbers.contains(number);
    }

    @Override
    public String toString() {
        return numbers.toString();
    }
}
