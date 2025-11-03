package lotto.domain.winningPolicy;

import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.Prize;

public interface WinningPolicy {
    boolean matches(Lotto lotto, Lotto winningLotto, BonusNumber bonusNumber);
    Prize getPrize();
}