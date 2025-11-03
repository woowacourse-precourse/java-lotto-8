package lotto.domain.winningPolicy;

import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.Prize;

public class BonusMatchPolicy implements WinningPolicy {

    @Override
    public boolean matches(Lotto lotto, Lotto winningLotto, BonusNumber bonusNumber) {
        return lotto.countMatch(winningLotto) == 5
                && lotto.contains(bonusNumber.value());
    }

    @Override
    public Prize getPrize() {
        return Prize.second;
    }
}