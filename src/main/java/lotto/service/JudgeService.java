package lotto.service;

import java.util.List;
import java.util.Optional;
import lotto.domain.entity.Lotto;
import lotto.domain.entity.Rank;
import lotto.domain.entity.Statistics;
import lotto.domain.entity.WinningNumbers;

public class JudgeService {

    public Statistics judge(List<Lotto> lottos, WinningNumbers winning) {
        Statistics statistics = new Statistics();
        for (Lotto lotto : lottos) {
            int match = countMatch(winning, lotto);
            boolean bonus = containsBonus(winning, lotto);
            Optional<Rank> rank = Rank.of(match, bonus);
            rank.ifPresent(statistics::add);
        }
        return statistics;
    }

    private int countMatch(WinningNumbers winning, Lotto lotto) {
        int cnt = 0;
        for (Integer number : lotto.getNumbers()) {
            if (winning.getMainNumbers().contains(number)) {
                cnt++;
            }
        }
        return cnt;
    }

    private boolean containsBonus(WinningNumbers winning, Lotto lotto) {
        int bonus = winning.getBonus();
        for (Integer number : lotto.getNumbers()) {
            if (number == bonus) return true;
        }
        return false;
    }
}
