package lotto.domain;

import lotto.exception.ErrorMessage;

public class WinningNumber {
    private final Lotto winningNumbers;
    private final BonusNumber bonusNumber;

    public WinningNumber(Lotto winningNumbers, BonusNumber bonusNumber) {
        validate(winningNumbers, bonusNumber);
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    private void validate(Lotto winningNumbers, BonusNumber bonusNumber) {
        if (bonusNumber.isMatching(winningNumbers)) {
            throw new IllegalArgumentException(
                ErrorMessage.BONUS_NUMBER_DUPLICATED_WINNING_NUMBER.getMessage());
        }
    }

    public Prize match(Lotto userNumbers) {
        int matchCount = userNumbers.countMatches(winningNumbers);
        boolean matchBonus = bonusNumber.isMatching(userNumbers);

        return Prize.valueOf(matchCount, matchBonus);
    }

}
