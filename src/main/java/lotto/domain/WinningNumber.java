package lotto.domain;

import java.util.Set;
import lotto.validator.LottoValidator;

public class WinningNumber {
    Set<Integer> winningNumbers;
    int winningBonusNumber;

    public WinningNumber(Set<Integer> winningNumbers, int winningBonusNumber) {
        LottoValidator.validateWinningAndBonusNumbers(winningNumbers, winningBonusNumber);
        this.winningNumbers = winningNumbers;
        this.winningBonusNumber = winningBonusNumber;
    }

    public int countSameNumbers(Lotto lotto) {
        return lotto.countSameNumbers(winningNumbers);
    }

    public boolean isBonusNumberContains(Lotto lotto) {
        return lotto.isBonusNumberContains(winningBonusNumber);
    }
}
