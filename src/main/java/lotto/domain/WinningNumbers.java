package lotto.domain;

import java.util.List;
import lotto.domain.validator.WinningNumbersValidator;

public class WinningNumbers {
    private final List<Integer> numbers;
    private final int bonusNumber;

    public WinningNumbers(List<Integer> numbers, int bonusNumber) {
        WinningNumbersValidator.validate(numbers, bonusNumber);
        this.numbers = numbers;
        this.bonusNumber = bonusNumber;
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public int getBonusNumber() {
        return bonusNumber;
    }

    public Rank calculateRank(Lotto lotto) {
        int matchCount = lotto.countMatched(numbers);
        boolean bonusMatched = lotto.contains(bonusNumber);
        return Rank.valueOf(matchCount, bonusMatched);
    }
}
