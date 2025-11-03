package lotto.model;

import java.util.List;

public class BonusNumber {
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;

    private final int bonusNumber;

    public BonusNumber(int bonusNumber, WinningLotto winningLotto) {
        validateRange(bonusNumber);
        validateDuplicate(bonusNumber, winningLotto.getNumbers());
        this.bonusNumber = bonusNumber;
    }

    private void validateRange(int value) {
        if (value < MIN_NUMBER || value > MAX_NUMBER) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이여야 합니다.");
        }
    }

    private void validateDuplicate(int value, List<Integer> winningNumbers) {
        if (winningNumbers.contains(value)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    public int getBonusNumber() {
        return bonusNumber;
    }
}
