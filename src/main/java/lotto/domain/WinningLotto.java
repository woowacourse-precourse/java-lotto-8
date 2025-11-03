package lotto.domain;

import lotto.global.error.ErrorMessage;

public class WinningLotto {
    private final Lotto winningNumbers;
    private final int bonusNumber;

    public WinningLotto(Lotto winningNumbers, int bonusNumber) {
        validateBonusNumber(winningNumbers, bonusNumber);
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    private void validateBonusNumber(Lotto winningNumbers, int bonusNumber) {
        if (bonusNumber < 1 || bonusNumber > 45) {
            throw new IllegalArgumentException(ErrorMessage.BONUS_NUMBER_OUT_OF_RANGE.getMessage());
        }
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(ErrorMessage.BONUS_NUMBER_DUPLICATED_WITH_WINNING_NUMBERS.getMessage());
        }
    }

    public Rank calculateRank(Lotto userLotto) {
        long matchCount = userLotto.getNumbers().stream()
                .filter(winningNumbers::contains)
                .count();

        boolean matchBonus = userLotto.contains(bonusNumber);

        return Rank.valueOf(matchCount, matchBonus);
    }
}