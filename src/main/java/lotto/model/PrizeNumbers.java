package lotto.model;

import java.util.List;
import lotto.global.Validator;

public class PrizeNumbers {

    private final List<Integer> prizes;

    private int bonusNumber;

    public PrizeNumbers(List<Integer> prizes) {
        Validator.validatePrizeNumbersSize(prizes);
        this.prizes = prizes;
    }

    public void addBonusNumber(int bonusNumber) {
        Validator.validateBonusNumberNotDuplicated(prizes, bonusNumber);
        this.bonusNumber = bonusNumber;
    }

    public int matchedNumbersCount(Lotto lotto) {
        return lotto.countMatches(prizes);
    }

    public boolean hasBonusNumber(Lotto lotto) {
        return lotto.contains(bonusNumber);
    }
}
