package lotto.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import lotto.util.Validator;

public class WinningLotto {
    private final List<Integer> numbers;
    private final int bonus;

    public WinningLotto(List<Integer> numbers, int bonus) {
        Validator.validateLottoNumbers(numbers);
        Validator.validateBonusNumber(bonus, numbers);

        List<Integer> sorted = new ArrayList<>(numbers);
        Collections.sort(sorted);
        this.numbers = Collections.unmodifiableList(sorted);
        this.bonus = bonus;
    }

    public int countMatch(Lotto lotto) {
        int count = 0;
        for (int n : lotto.getNumbers()) {
            if (numbers.contains(n)) count++;
        }
        return count;
    }

    public boolean hasBonus(Lotto lotto) {
        return lotto.getNumbers().contains(bonus);
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public int getBonus() {
        return bonus;
    }
}
