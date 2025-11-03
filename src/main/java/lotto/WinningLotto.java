package lotto;

public class WinningLotto {
    private final Lotto winningNumbers;
    private final int bonusNumber;

    public WinningLotto(Lotto winningNumbers, int bonusNumber) {
        validateBonusNumber(winningNumbers, bonusNumber);
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    private void validateBonusNumber(Lotto winningNumbers, int bonusNumber) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(lotto.Config.ERROR_BONUS_DUPLICATE);
        }
    }

    public Rank calculateRank(Lotto userLotto) {
        int matchCount = countMatches(userLotto);
        boolean hasBonus = userLotto.contains(bonusNumber);

        return Rank.valueOf(matchCount, hasBonus);
    }

    private int countMatches(Lotto userLotto) {
        return (int) userLotto.getNumbers().stream()
                .filter(winningNumbers::contains)
                .count();
    }
}