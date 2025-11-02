package lotto.domain;

import lotto.util.BonusNumberValidator;

public class WinningLotto {
    private final Lotto winningNumbers;
    private Integer bonusNumber;

    public WinningLotto(Lotto winningNumbers) {
        this.winningNumbers = winningNumbers;
    }

    public WinningLotto(Lotto winningNumbers, Integer bonusNumber) {
        BonusNumberValidator.validateBonusNumber(bonusNumber, winningNumbers);
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    public Lotto getWinningNumbers() {
        return winningNumbers;
    }

    public Integer getBonusNumber() {
        return bonusNumber;
    }
}
