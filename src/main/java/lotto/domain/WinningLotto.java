package lotto.domain;

import lotto.constants.ErrorMessage;

public class WinningLotto {
    private final Lotto winningLotto;
    private final int bonusNumber;

    public WinningLotto(Lotto winningLotto, int bonusNumber) {
        validate(winningLotto, bonusNumber);
        this.winningLotto = winningLotto;
        this.bonusNumber = bonusNumber;
    }

    // 보너스 번호와 당첨 번호 중복 확인
    private void validate(Lotto winningLotto, int bonusNumber) {
        if (winningLotto.contains(bonusNumber)) {
            throw new IllegalArgumentException(ErrorMessage.DUPLICATE_BONNUS_NUMBER.getMessage());
        }
    }

    public Rank check(Lotto userLotto) {
        int matchCount = userLotto.getMatchCount(winningLotto);
        boolean hasBonus = userLotto.contains(bonusNumber);

        return Rank.valueOf(matchCount, hasBonus);
    }
}
