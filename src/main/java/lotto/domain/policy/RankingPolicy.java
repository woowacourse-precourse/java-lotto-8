package lotto.domain.policy;

import lotto.domain.model.Lotto;
import lotto.domain.model.WinningNumbers;
import lotto.domain.rule.Rank;

public interface RankingPolicy {
    Rank decide(Lotto ticket, WinningNumbers winning);
}
