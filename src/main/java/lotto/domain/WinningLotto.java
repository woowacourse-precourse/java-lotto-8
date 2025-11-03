package lotto.domain;

import lotto.exception.ErrorMessage;

public class WinningLotto {
    private final Lotto winningNumbers;
    private final BonusNumber bonusNumber;

    public WinningLotto(Lotto winningNumbers, BonusNumber bonusNumber) {
        validateDuplicate(winningNumbers, bonusNumber);
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    public Lotto getWinningLotto() {
        return winningNumbers;
    }

    public BonusNumber getBonusNumber() {
        return bonusNumber;
    }

    private void validateDuplicate(Lotto winningNumbers, BonusNumber bonusNumber) {
        if (winningNumbers.contains(bonusNumber.getNumber())) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_LOTTO_BONUS_DUPLICATE);
        }
    }

    public Rank determineRank(Lotto userLotto) {
        int matchCount = winningNumbers.countMatches(userLotto);
        boolean bonusMatch = userLotto.contains(bonusNumber.getNumber());
        return Rank.from(matchCount, bonusMatch);
    }
}
