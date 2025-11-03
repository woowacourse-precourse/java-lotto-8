package lotto.domain.winningPolicy;

import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.Prize;

public class MatchCountPolicy implements WinningPolicy {

    private final int matchCount;
    private final Prize prize;

    public MatchCountPolicy(int matchCount, Prize prize) {
        this.matchCount = matchCount;
        this.prize = prize;
    }

    @Override
    public boolean matches(Lotto lotto, Lotto winningLotto, BonusNumber bonusNumber) {
        return lotto.countMatch(winningLotto) == matchCount;
    }

    @Override
    public Prize getPrize() {
        return prize;
    }
}