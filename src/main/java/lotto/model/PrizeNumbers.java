package lotto.model;

import static lotto.global.StringFormats.ERROR_WRONG_BONUS_NUMBER;

import java.util.List;

public class PrizeNumbers {

    private final List<Integer> prizes;

    private int bonusNumber;

    public PrizeNumbers(List<Integer> prizes) {
        this.prizes = prizes;
    }

    public void addBonusNumber(int bonusNumber) {
        validateNotDuplicated(bonusNumber);
        this.bonusNumber = bonusNumber;
    }

    public int matchedNumbersCount(Lotto lotto) {
        return lotto.countMatches(prizes);
    }

    public boolean hasBonusNumber(Lotto lotto) {
        return lotto.contains(bonusNumber);
    }

    private void validateNotDuplicated(int bonusNumber) {
        if (prizes.contains(bonusNumber)) {
            throw new IllegalArgumentException(ERROR_WRONG_BONUS_NUMBER);
        }
    }
}
