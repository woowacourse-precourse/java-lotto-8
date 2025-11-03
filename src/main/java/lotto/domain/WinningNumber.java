package lotto.domain;

import java.util.List;

public class WinningNumber {
    private final List<Integer> winningNumbers;
    private final Integer bonusNumber;

    public WinningNumber(List<Integer> winningNumbers, int bonusNumber) {
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }


    public boolean containsNumber(Integer number) {
        return winningNumbers.contains(number);
    }

    public boolean containsBonusNumber(List<Integer> numbers) {
        return numbers.contains(bonusNumber);
    }
}
