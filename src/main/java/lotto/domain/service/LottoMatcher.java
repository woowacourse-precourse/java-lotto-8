package lotto.domain.service;

import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import lotto.domain.model.Lotto;
import lotto.domain.model.Lottos;
import lotto.domain.model.Rank;
import lotto.domain.model.WinningNumbers;

public final class LottoMatcher {

    public Rank judge(Lotto ticket, WinningNumbers winning) {
        List<Integer> t = ticket.numbersView();
        List<Integer> w = winning.numbersView();
        int match = countMatches(t, w);
        boolean bonus = t.contains(winning.bonus());
        return Rank.from(match, bonus);
    }

    public Map<Rank, Integer> tally(Lottos tickets, WinningNumbers winning) {
        EnumMap<Rank, Integer> counts = new EnumMap<>(Rank.class);
        for (Rank r : Rank.values()) {
            counts.put(r, 0);
        }
        for (Lotto t : tickets.view()) {
            Rank r = judge(t, winning);
            counts.put(r, counts.get(r) + 1);
        }
        return counts;
    }

    private int countMatches(List<Integer> a, List<Integer> b) {
        Set<Integer> set = new HashSet<>(b);
        int cnt = 0;
        for (Integer x : a) {
            if (set.contains(x)) cnt++;
        }
        return cnt;
    }
}
