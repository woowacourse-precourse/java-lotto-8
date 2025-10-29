package lotto.valid.domain;

import lotto.valid.error.ErrorMessage;

import java.util.List;

public class WinLotto {

    private final Lotto winningNumbers;
    private final int bonusNumber;

    public WinLotto(List<Integer> mainNumbers, int bonusNumber) {
        this.winningNumbers = new Lotto(mainNumbers);
        validateBonusNumber(bonusNumber, mainNumbers);
        this.bonusNumber = bonusNumber;
    }

    private void validateBonusNumber(int bonusNumber, List<Integer> mainNumbers) {
        if (bonusNumber < 1 || bonusNumber > 45) {
            throw ErrorMessage.INVALID_NUMBER_RANGE.exception();
        }
        if (mainNumbers.contains(bonusNumber)) {
            throw ErrorMessage.INVALID_BONUS_DUP.exception();
        }
    }

    public Lotto getWinningNumbers() {
        return winningNumbers;
    }

    public int getBonusNumber() {
        return bonusNumber;
    }
}