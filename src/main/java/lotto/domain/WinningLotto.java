package lotto.domain;

public class WinningLotto {

    private final Lotto winningNumbers;
    private final int bonusNumber;

    public WinningLotto(Lotto winningNumbers, int bonusNumber) {
        validateBonusDuplication(winningNumbers, bonusNumber);
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    private void validateBonusDuplication(Lotto winningNumbers, int bonusNumber) {
        if (winningNumbers.containsNumber(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    public LottoRank match(Lotto userLotto) {
        int matchCount = userLotto.countMatchingNumbers(winningNumbers);
        boolean hasBonus = userLotto.containsNumber(bonusNumber);

        return LottoRank.of(matchCount, hasBonus);
    }
}