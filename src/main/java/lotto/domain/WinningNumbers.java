package lotto.domain;

import lotto.Lotto;

import java.util.*;

import static lotto.support.Constants.*;
import static lotto.support.Messages.*;

public class WinningNumbers {

    private final List<Integer> numbers; // 오름차순 불변
    private final int bonus;

    public WinningNumbers(List<Integer> numbers, int bonus) {
        validateNotNull(numbers);
        validateSize(numbers);
        validateRange(numbers);
        validateUnique(numbers);
        validateBonusRange(bonus);
        validateBonusNotDuplicated(numbers, bonus);
        this.numbers = toSortedUnmodifiable(numbers);
        this.bonus = bonus;
    }

    private void validateNotNull(List<Integer> numbers) {
        if (numbers == null) throw new IllegalArgumentException(ERR_WIN_SIZE);
    }

    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != LOTTO_SIZE) throw new IllegalArgumentException(ERR_WIN_SIZE);
    }

    private void validateRange(List<Integer> numbers) {
        for (Integer n : numbers) {
            if (n == null || n < MIN_NUMBER || n > MAX_NUMBER) {
                throw new IllegalArgumentException(ERR_RANGE);
            }
        }
    }

    private void validateUnique(List<Integer> numbers) {
        if (new HashSet<>(numbers).size() != numbers.size()) {
            throw new IllegalArgumentException(ERR_DUPLICATE);
        }
    }

    private void validateBonusRange(int bonus) {
        if (bonus < MIN_NUMBER || bonus > MAX_NUMBER) {
            throw new IllegalArgumentException(ERR_BONUS_RANGE);
        }
    }

    private void validateBonusNotDuplicated(List<Integer> numbers, int bonus) {
        if (numbers.contains(bonus)) {
            throw new IllegalArgumentException(ERR_BONUS_DUP);
        }
    }

    private List<Integer> toSortedUnmodifiable(List<Integer> numbers) {
        List<Integer> copy = new ArrayList<>(numbers);
        Collections.sort(copy);
        return Collections.unmodifiableList(copy);
    }

    public int countMatches(Lotto lotto) {
        int count = 0;
        for (Integer n : lotto.getNumbers()) {
            if (numbers.contains(n)) count++;
        }
        return count;
    }

    public boolean isBonusMatched(Lotto lotto) {
        return lotto.getNumbers().contains(bonus);
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public int getBonus() {
        return bonus;
    }
}
