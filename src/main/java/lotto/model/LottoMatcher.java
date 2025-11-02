package lotto.model;

import static lotto.constants.LottoConstant.MAXIMUM_NUMBER;
import static lotto.constants.LottoConstant.MINIMUM_NUMBER;
import static lotto.exception.LottoErrorMessage.BONUS_NUMBER_OUT_OF_RANGE;
import static lotto.exception.LottoErrorMessage.WINNING_NUMBER_OUT_OF_RANGE;

import java.util.List;

public class LottoMatcher {
    private final int bonusNumber;
    private final List<Integer> winningNumbers;

    public LottoMatcher(int bonusNumber, List<Integer> winningNumbers) {
        validateBonusNumber(bonusNumber);
        validateWinningNumbers(winningNumbers);

        this.bonusNumber = bonusNumber;
        this.winningNumbers = winningNumbers;
    }

    private void validateBonusNumber(int number) {
        if (number > MAXIMUM_NUMBER || number < MINIMUM_NUMBER) {
            throw new IllegalArgumentException(BONUS_NUMBER_OUT_OF_RANGE.getMessage());
        }
    }

    private void validateWinningNumbers(List<Integer> numbers) {
        boolean isOutOfRange = numbers.stream()
                .anyMatch(number -> number <= MAXIMUM_NUMBER && number >= MINIMUM_NUMBER);
        if (isOutOfRange) {
            throw new IllegalArgumentException(WINNING_NUMBER_OUT_OF_RANGE.getMessage());
        }
    }

    public boolean isHasBonusNumber(List<Integer> numbers) {
        return numbers.contains(bonusNumber);
    }

    public int countWinningNumber(List<Integer> numbers) {
        return (int) numbers.stream()
                .filter(winningNumbers::contains)
                .count();
    }
}
