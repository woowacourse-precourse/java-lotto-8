package lotto.domain;

import java.util.List;

import static lotto.enums.ErrorMessages.BONUS_NUMBER_NOT_DUPLICATE;

public class WinningNumber {
    private final List<Integer> winningNumbers;
    private final Integer bonusNumber;

    public WinningNumber(List<Integer> winningNumbers, int bonusNumber) {
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
        validateWinningNumber();
    }

    private void validateWinningNumber() {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(BONUS_NUMBER_NOT_DUPLICATE.getMessage());
        }
    }

    public boolean containsNumber(Integer number) {
        return winningNumbers.contains(number);
    }

    public boolean containsBonusNumber(List<Integer> numbers) {
        return numbers.contains(bonusNumber);
    }
}
