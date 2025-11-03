package lotto;

public class WinningLotto {
    private final Lotto winningNumbers;
    private final int bonusNumber;

    WinningLotto(Lotto winningNumbers, int bonusNumber) {
        validateDuplication(winningNumbers, bonusNumber);
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    private void validateDuplication(Lotto winningNumbers, int bonusNumber) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(ErrorMessage.BONUS_DUPLICATE.getMessage());
        }
    }

    Rank calculateRank(Lotto lotto) {
        int matchCount = lotto.countMatches(winningNumbers);
        boolean hasBonus = lotto.contains(bonusNumber);

        return Rank.valueOf(matchCount, hasBonus);
    }
}
