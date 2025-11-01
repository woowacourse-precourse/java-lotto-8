package lotto.domain;

import lotto.Lotto;

public class WinningLotto {
    private final Lotto winningNumbers;
    private final int bonusNumber;

    public WinningLotto(Lotto winningNumbers, int bonusNumber) {
        validateBonusNumber(winningNumbers, bonusNumber);
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    private void validateBonusNumber(Lotto winningNumbers, int bonusNumber) {
        // 보너스 번호 자체의 범위 검증 (1-45)
        if (bonusNumber < Lotto.MIN_LOTTO_NUMBER || bonusNumber > Lotto.MAX_LOTTO_NUMBER) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
        // 당첨 번호와 보너스 번호의 중복 검증
        if (winningNumbers.containsNumber(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    public Rank calculateRank(Lotto userLotto) {
        int matchCount = userLotto.countMatch(winningNumbers);
        boolean hasBonus = userLotto.containsNumber(bonusNumber);

        return Rank.valueOf(matchCount, hasBonus);
    }
}
