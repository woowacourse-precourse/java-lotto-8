package lotto.model;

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
            throw new IllegalArgumentException("보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }
}
