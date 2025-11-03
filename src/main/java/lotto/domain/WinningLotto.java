package lotto.domain;

import lotto.Lotto;

public class WinningLotto {
    private final Lotto winningLotto;
    private final int bonusNumber;

    public WinningLotto(Lotto winningLotto, int bonusNumber) {
        validateBonus(winningLotto, bonusNumber);
        this.winningLotto = winningLotto;
        this.bonusNumber = bonusNumber;
    }

    // 보너스 번호 유효성 검증 (15라인 제한 준수)
    private void validateBonus(Lotto winningLotto, int bonusNumber) {
        validateBonusRange(bonusNumber);
        validateBonusDuplication(winningLotto, bonusNumber);
    }

    private void validateBonusRange(int bonusNumber) {
        if (bonusNumber < 1 || bonusNumber > 45) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    private void validateBonusDuplication(Lotto winningLotto, int bonusNumber) {
        if (winningLotto.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    // 구매 로또의 등수를 결정
    public LottoRank match(Lotto userLotto) {
        int matchCount = userLotto.countMatches(winningLotto);
        boolean matchBonus = userLotto.contains(bonusNumber);

        return LottoRank.valueOf(matchCount, matchBonus);
    }
}