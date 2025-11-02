package lotto;

import lotto.constant.ErrorMessage;

public class WinningTicket {
    private final WinningNumbers winningNumbers;
    private final BonusNumber bonusNumber;
    
    public WinningTicket(WinningNumbers winningNumbers, BonusNumber bonusNumber) {
        validateBonusNotInWinning(winningNumbers, bonusNumber);
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    private static void validateBonusNotInWinning(WinningNumbers winningNumbers, BonusNumber bonusNumber) {
        if (winningNumbers.contains(bonusNumber.getNumber())) {
            throw new IllegalArgumentException(ErrorMessage.BONUS_DUPLICATED_WITH_WINNING.getMessage());
        }
    }

    public WinningNumbers getWinningNumbers() {
        return winningNumbers;
    }

    public BonusNumber getBonusNumber() {
        return bonusNumber;
    }
}