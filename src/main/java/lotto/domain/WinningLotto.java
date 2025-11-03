package lotto.domain;

public class WinningLotto {
    private final Lotto winningNumbers;
    private final Integer bonusNumber;

    public WinningLotto(Lotto winningNumbers, Integer bonusNumber) {
        validateBonusNumber(winningNumbers, bonusNumber);
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    private void validateBonusNumber(Lotto winningNumbers, int bonusNumber) {
        if (winningNumbers.getNumbers().contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    public Rank calculateRank(Lotto lotto) {
        return lotto.compare(winningNumbers, bonusNumber);
    }
}
