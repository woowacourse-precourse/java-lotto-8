package lotto.Model;

import static lotto.Constant.LottoConstant.*;

import java.util.Collections;
import java.util.List;
import lotto.Utils.ErrorMessages;

public record WinningLotto(List<Integer> winningNumbers, int bonusNumber) {

    public WinningLotto {
        validateWinningNumbers(winningNumbers);
        validateBonusNumber(winningNumbers, bonusNumber);
    }

    @Override
    public List<Integer> winningNumbers() {
        return Collections.unmodifiableList(winningNumbers);
    }

    private void validateWinningNumbers(List<Integer> numbers) {
        if (numbers.size() != LOTTO_NUMBER_COUNT.getValue()) {
            throw new IllegalArgumentException(
                ErrorMessages.INVALID_LOTTO_NUMBER_COUNT);
        }
        if (numbers.stream().distinct().count() != LOTTO_NUMBER_COUNT.getValue()) {
            throw new IllegalArgumentException(
                ErrorMessages.DUPLICATE_LOTTO_NUMBERS);
        }
        if (numbers.stream()
            .anyMatch(num -> num < MIN_LOTTO_NUMBER.getValue()
                || num > MAX_LOTTO_NUMBER.getValue())) {
            throw new IllegalArgumentException(
                ErrorMessages.INVALID_LOTTO_NUMBER_RANGE);
        }
    }

    private void validateBonusNumber(List<Integer> winningNumbers, int bonusNumber) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(
                ErrorMessages.DUPLICATE_BONUS_NUMBER);
        }
        if (bonusNumber < MIN_LOTTO_NUMBER.getValue()
            || bonusNumber > MAX_LOTTO_NUMBER.getValue()) {
            throw new IllegalArgumentException(
                ErrorMessages.INVALID_LOTTO_NUMBER_RANGE);
        }
    }
}
