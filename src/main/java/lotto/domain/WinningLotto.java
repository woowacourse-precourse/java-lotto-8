package lotto.domain;

public class WinningLotto {

    private final Lotto winningNumbers;
    private final int bonusNumber;

    public WinningLotto(Lotto winningNumbers, int bonusNumber) {
        validateBonusNumber(winningNumbers, bonusNumber);
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    // 보너스 번호가 당첨 번호와 중복되는지 검증
    private void validateBonusNumber(Lotto winningNumbers, int bonusNumber) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    // 등수를 계산
    public Rank calculateRank(Lotto userLotto) {
        int matchCount = userLotto.countMatches(winningNumbers);
        boolean hasBonus = userLotto.contains(bonusNumber);

        return Rank.valueOf(matchCount, hasBonus);
    }
}