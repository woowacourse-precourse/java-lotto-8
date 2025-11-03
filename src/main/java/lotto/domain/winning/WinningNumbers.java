package lotto.domain.winning;

import lotto.exception.ExceptionMessage;
import lotto.exception.LottoException;

public class WinningNumbers {
    private final WinningLotto winningLotto;
    private final BonusNumber bonusNumber;

    public WinningNumbers(WinningLotto winningLotto, BonusNumber bonusNumber) {
        validateIsDuplicates(winningLotto, bonusNumber);
        this.winningLotto = winningLotto;
        this.bonusNumber = bonusNumber;
    }

    private void validateIsDuplicates (WinningLotto winningLotto, BonusNumber bonusNumber) {
        if(winningLotto.getNumbers().contains(bonusNumber.getNumber())) {
            throw new LottoException(ExceptionMessage.WINNING_NUMBERS_IS_DUPLICATED);
        }
    }
}
