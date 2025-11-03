package lotto.domain.policy;

import lotto.domain.model.Lotto;
import lotto.domain.model.WinningNumbers;
import lotto.domain.rule.Rank;

public class DefaultRankingPolicy implements RankingPolicy {

    @Override
    public Rank decide(Lotto ticket, WinningNumbers winning) {
        int match = (int) ticket.getNumbers().stream()
                .filter(n -> winning.getWinningLotto().getNumbers().contains(n))
                .count();
        boolean bonusMatch = ticket.getNumbers().contains(winning.getBonus());
        return Rank.from(match, bonusMatch);
    }
}
