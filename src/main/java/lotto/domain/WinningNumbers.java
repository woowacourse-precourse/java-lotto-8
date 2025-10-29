package lotto.domain;

import static lotto.common.constants.ErrorMessage.ERROR_DUPLICATED;
import static lotto.common.constants.ErrorMessage.ERROR_RANGE;
import static lotto.common.constants.ErrorMessage.ERROR_SIZE;
import static lotto.common.constants.LottoConstant.LOTTO_MAX_NUMBER;
import static lotto.common.constants.LottoConstant.LOTTO_MIN_NUMBER;
import static lotto.common.constants.LottoConstant.LOTTO_SIZE;
import static lotto.common.exception.ExceptionFactory.illegalArgumentException;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WinningNumbers {

    private final List<Integer> numbers;
    private final int bonus;

    public WinningNumbers(List<Integer> numbers, int bonus) {
        validateNumbers(numbers);
        validateBonus(numbers, bonus);
        this.numbers = numbers;
        this.bonus = bonus;
    }

    private void validateNumbers(List<Integer> numbers) {
        if (numbers.size() != LOTTO_SIZE) {
            throw illegalArgumentException(ERROR_SIZE);
        }

        if (numbers.stream().anyMatch(number -> number < LOTTO_MIN_NUMBER || number > LOTTO_MAX_NUMBER)) {
            throw illegalArgumentException(ERROR_RANGE);
        }

        Set<Integer> distinct = new HashSet<>(numbers);
        if (distinct.size() != numbers.size()) {
            throw illegalArgumentException(ERROR_DUPLICATED);
        }
    }

    private void validateBonus(List<Integer> numbers, int bonus) {
        if (bonus < LOTTO_MIN_NUMBER || bonus > LOTTO_MAX_NUMBER) {
            throw illegalArgumentException(ERROR_RANGE);
        }
        if (numbers.contains(bonus)) {
            throw illegalArgumentException(ERROR_DUPLICATED);
        }
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public int getBonus() {
        return bonus;
    }
}
